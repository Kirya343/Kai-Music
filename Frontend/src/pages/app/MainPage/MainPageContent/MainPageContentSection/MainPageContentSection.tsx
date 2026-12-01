import clsx from "clsx";
import styles from "./MainPageContentSection.module.scss"
import { HTMLAttributes, ReactNode } from "react";

interface MainPageContentSectionProps extends HTMLAttributes<HTMLDivElement> {
    children: ReactNode;
    title: string;
    action?: ISectionAction;
    headerContent?: ReactNode;
}

interface ISectionAction {
    title: string;
    func?: () => void;
}

const MainPageContentSection = ({
    className, 
    title, 
    action, 
    children, 
    headerContent,
    ...divProps
}: MainPageContentSectionProps) => {

    return (
        <section className={clsx(styles.section, className)} {...divProps}>
            <div className={styles.header}>
                <h2>{title}</h2>
                {action && (
                    <button
                        type="button"
                        className={styles.action}
                        onClick={action.func}
                    >
                        {action.title}
                    </button>
                )}
                {headerContent}
            </div>
            {children}
        </section>
    )
}

export default MainPageContentSection;