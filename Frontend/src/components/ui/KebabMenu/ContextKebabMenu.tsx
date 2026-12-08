"use client";

import { ReactNode, useEffect, useRef } from "react";
import { useContextMenu } from "@/lib/common/ContextMenuContext";
import { IKebabAction } from "./KebabMenu";

const CONTEXT_MENU_ATTRIBUTE = "data-context-kebab";

export const ContextKebabMenu = ({
    actions,
    children
}: {
    actions: IKebabAction[];
    children: ReactNode;
}) => {
    const { register } = useContextMenu();
    const ref = useRef<HTMLDivElement>(null);

    useEffect(() => {
        const element = ref.current;

        if (!element) {
            return;
        }

        return register(element, actions);
    }, [register, actions]);

    return (
        <div
            ref={ref}
            {...{ [CONTEXT_MENU_ATTRIBUTE]: "" }}
        >
            {children}
        </div>
    );
};


export default ContextKebabMenu;