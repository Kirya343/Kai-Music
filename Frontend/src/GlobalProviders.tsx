import { ReactNode } from "react";
import { GlobalProvider } from "@common";
import { AuthProvider } from "@user";
import { WebSocketProvider } from "@websocket";

export const GlobalProviders = ({ children }: {children: ReactNode}) => {
    return (
        <GlobalProvider>
            <AuthProvider>
                <WebSocketProvider>
                    {children}
                </WebSocketProvider>
            </AuthProvider>
        </GlobalProvider>
    );
};