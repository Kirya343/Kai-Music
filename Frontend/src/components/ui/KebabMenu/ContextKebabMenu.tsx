"use client";

import { cloneElement, Fragment, isValidElement, ReactElement, useEffect, useRef } from "react";
import { useContextMenu } from "@/lib/common/ContextMenuContext";
import { IKebabAction } from "./KebabMenu";

const CONTEXT_MENU_ATTRIBUTE = "data-context-kebab";

export const ContextKebabMenu = ({
    actions,
    children
}: {
    actions: IKebabAction[];
    children: ReactElement;
}) => {
    const { register } = useContextMenu();
    const ref = useRef<HTMLElement | null>(null);

    useEffect(() => {
        if (!ref.current) {
            return;
        }

        return register(ref.current, actions);
    }, [register, actions]);

    if (!isValidElement(children) || children.type === Fragment) {
        throw new Error(
            "[ContextKebabMenu] Children must be a single DOM element or a component that forwards its ref."
        );
    }

    return cloneElement(children, {
        [CONTEXT_MENU_ATTRIBUTE]: "",
        ref: (node: HTMLElement | null) => {
            ref.current = node;

            const childRef = (
                children.props as { ref?: (node: HTMLElement | null) => void }
            ).ref;

            if (typeof childRef === "function") {
                childRef(node);
            }
        }
    } as any);
};


export default ContextKebabMenu;