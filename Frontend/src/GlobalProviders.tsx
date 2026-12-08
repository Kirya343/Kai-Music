import { ReactNode } from "react";
import { GlobalProvider } from "@common";
import { AuthProvider } from "@user";
import { WebSocketProvider } from "@websocket";
import { ContextMenuProvider } from "./lib/common/ContextMenuContext";

export const GlobalProviders = ({ children }: {children: ReactNode}) => {
    return (
        <GlobalProvider>
            <AuthProvider>
                <WebSocketProvider>
                    <ContextMenuProvider>
                        {children}
                    </ContextMenuProvider>
                </WebSocketProvider>
            </AuthProvider>
        </GlobalProvider>
    );
};