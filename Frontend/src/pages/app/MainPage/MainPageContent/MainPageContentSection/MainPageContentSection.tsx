import clsx from "clsx";
import styles from "./MainPageContentSection.module.scss"
import { HTMLAttributes, ReactNode } from "react";

interface MainPageContentSectionProps extends HTMLAttributes<HTMLDivElement> {
    children: ReactNode;
    header: ReactNode;
}

const MainPageContentSection = ({className, ...divProps}: MainPageContentSectionProps) => {
    return (
        <section className={clsx(styles.sectionBlock, className)} {...divProps}>
            
        </section>
    )
}

export default MainPageContentSection;