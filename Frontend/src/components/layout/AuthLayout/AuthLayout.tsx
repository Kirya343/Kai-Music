import clsx from "clsx";
import styles from "./AuthLayout.module.scss"
import type { ReactNode } from "react";
import { LoadingSpinnerIcon } from "@/assets/icons";
import { IUserFeedback } from "@common";


interface AuthlayoutProps {
    title: string;
    feedBack: IUserFeedback | "loading" | null;
    inputs: ReactNode;
    links: ReactNode;
}

/**
 * AuthLayout if layout for auth-pages to keep same style
 * 
 * @param title is page title
 * @param message is that returns by API
 * @param inputs is form of inputs that are needed for action (ex: Register or Login)
 * @param links is place for quick lincks to other pages (ex: switch Login to Register)
 */
const AuthLayout = ({ title, feedBack, inputs, links }: AuthlayoutProps) => {
    return (
       <div className={styles.body}>

            <div className={styles.formWrap} role="main">
                
                <div className={styles.logo}>
                    <img src="/image/logo.svg"/>
                </div>

                <h1>{title}</h1>

                {feedBack && (
                    <div className={styles.feedBackContainer}>
                        {feedBack === "loading" ? (
                            <div className={clsx(styles.feedBackContainer)}>
                                <LoadingSpinnerIcon/>
                            </div>
                        ) : (
                            <div className={clsx(styles.feedBack, styles[feedBack.status])}>
                                {feedBack?.message}
                            </div>
                        )}
                    </div>
                )}

                <div className={styles.inputs}>
                    {inputs}
                </div>

                <div className={styles.links}>
                    {links}
                </div>

            </div>
       </div> 
    )
}

export default AuthLayout;