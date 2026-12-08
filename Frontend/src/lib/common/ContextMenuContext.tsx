import { IKebabAction } from "@/components/ui/KebabMenu/KebabMenu";
import * as ContextMenu from "@radix-ui/react-context-menu";
import { createContext, ReactNode, useCallback, useContext, useEffect, useRef, useState } from "react";
import { styles } from "@/components/ui/KebabMenu/KebabMenu"
import { loggerFactory } from "./utils";

interface MenuRegistration {
    id: symbol;
    element: HTMLElement;
    actions: IKebabAction[];
}

interface ContextMenuContextValue {
    register: (
        element: HTMLElement,
        actions: IKebabAction[]
    ) => () => void;
}

interface ContextMenuProviderProps {
    children: ReactNode;
}

const ContextMenuContext = createContext<ContextMenuContextValue | null>(null);

const CONTEXT_MENU_ATTRIBUTE = "data-context-kebab";

const logger = loggerFactory.getLogger("ContextMenuProvider")

export const useContextMenu = () => {
    const context = useContext(ContextMenuContext);

    if (!context) {
        throw new Error(
            "useContextMenu must be used within ContextMenuProvider"
        );
    }

    return context;
};

export const ContextMenuProvider = ({
    children
}: ContextMenuProviderProps) => {
    const registrations = useRef<Map<symbol, MenuRegistration>>(
        new Map()
    );

    const [activeActions, setActiveActions] = useState<IKebabAction[]>([]);
    const [open, setOpen] = useState(false);

    const triggerRef = useRef<HTMLButtonElement>(null);

    const register = useCallback((
        element: HTMLElement,
        actions: IKebabAction[]
    ) => {
        if (!(element instanceof HTMLElement)) {
            logger.error("[ContextMenu] Invalid registration element", element);
            return () => {};
        }

        const id = Symbol("context-menu");

        registrations.current.set(id, {
            id,
            element,
            actions
        });

        logger.debug("[ContextMenu] REGISTER", {
            id: id.toString(),
            element,
            html: element.outerHTML.slice(0, 300),
            actions: actions.map(action => action.title)
        });

        return () => {
            logger.debug("[ContextMenu] UNREGISTER", id.toString());
            registrations.current.delete(id);
        };
    }, []);

    useEffect(() => {
        const handleContextMenu = (event: MouseEvent) => {
            const target = event.target;

            if (!(target instanceof Element)) {
                return;
            }

            const menuElement = target.closest(
                `[${CONTEXT_MENU_ATTRIBUTE}]`
            );

            if (!menuElement) {
                return;
            }

            const registration = Array.from(
                registrations.current.values()
            ).find((item) => item.element === menuElement);

            if (!registration) {
                return;
            }

            const filtered = registration.actions.filter(
                (action) => action.access ?? true
            );

            if (filtered.length === 0) {
                return;
            }

            event.preventDefault();

            setActiveActions(filtered);

            triggerRef.current?.dispatchEvent(
                new MouseEvent("contextmenu", {
                    bubbles: true,
                    cancelable: true,
                    clientX: event.clientX,
                    clientY: event.clientY,
                    button: 2
                })
            );

            setOpen(true);
        };

        document.addEventListener(
            "contextmenu",
            handleContextMenu
        );

        return () => {
            document.removeEventListener(
                "contextmenu",
                handleContextMenu
            );
        };
    }, []);

    const contextValue = {
        register
    };

    return (
        <ContextMenuContext.Provider value={contextValue}>
            {children}

            <ContextMenu.Root
                open={open}
                onOpenChange={setOpen}
            >
                <ContextMenu.Trigger asChild>
                    <button
                        ref={triggerRef}
                        type="button"
                        tabIndex={-1}
                        aria-hidden="true"
                        style={{
                            position: "fixed",
                            left: 0,
                            top: 0,
                            width: 1,
                            height: 1,
                            opacity: 0,
                            pointerEvents: "none"
                        }}
                    />
                </ContextMenu.Trigger>

                <ContextMenu.Portal>
                    <ContextMenu.Content
                        className={styles.list}
                        onCloseAutoFocus={(event) => {
                            event.preventDefault();
                        }}
                    >
                        {activeActions.map((action) => (
                            <ContextMenu.Item
                                key={action.title}
                                className={styles.item}
                                onSelect={action.func}
                            >
                                {action.icon && (
                                    <div className={styles.itemIcon}>
                                        {action.icon}
                                    </div>
                                )}

                                <span>{action.title}</span>
                            </ContextMenu.Item>
                        ))}
                    </ContextMenu.Content>
                </ContextMenu.Portal>
            </ContextMenu.Root>
        </ContextMenuContext.Provider>
    );
};