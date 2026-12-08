import { IKebabAction } from "@/components/ui/KebabMenu/KebabMenu";
import KebabMenu from "@/components/ui/KebabMenu/KebabMenu";
import styles from "./TrackActions.module.scss";
import { ITrackAction } from "../../types";
import { HTMLAttributes } from "react";
import clsx from "clsx";

interface TrackActionsProps extends HTMLAttributes<HTMLDivElement> {
    actions: ITrackAction[];
    extraActions?: IKebabAction[];
}

export const TrackActions = ({
    actions,
    extraActions,
    className
}: TrackActionsProps) => {
    return (
        <div className={clsx(className, styles.actions)}>
            {actions.map(action => (
                <button
                    key={action.title}
                    title={action.title}
                    onClick={event => {
                        event.stopPropagation();
                        action.func();
                    }}
                >
                    {action.icon}
                </button>
            ))}

            {extraActions && (
                <KebabMenu actions={extraActions} />
            )}
        </div>
    );
};