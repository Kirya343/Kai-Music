import {
    createBrowserRouter,
} from "react-router-dom";

import RootLayout from "./components/layout/RootLayout/RootLayout";
import MainLayout from "./components/layout/MainLayout/MainLayout";
import AppLayout from "./components/layout/AppLayout/AppLayout";

import PrivateRoute from "./PrivateRoute";

import {
    LoginPage,
    LoginSuccessPage,
    LogoutPage,
    MainPage,
    RegisterPage
} from "./pages";

import HomePage from "./pages/HomePage/HomePage";
import RoomPage from "./pages/app/RoomPage/RoomPage";
import LibraryPage from "./pages/app/LibraryPage/LibraryPage";
import PlaylistsPage from "./pages/app/playlists/PlaylistsPage/PlaylistsPage";
import PlaylistPage from "./pages/app/playlists/PlaylistPage/PlaylistPage";
import ProfilePage from "./pages/app/account/ProfilePage/ProfilePage";

export const router = createBrowserRouter([
    {
        element: <RootLayout />,
        children: [
            {
                element: <MainLayout />,
                children: [
                    {
                        index: true,
                        element: <HomePage />
                    },
                    {
                        path: "login",
                        element: <LoginPage />
                    },
                    {
                        path: "register",
                        element: <RegisterPage />
                    },
                    {
                        path: "login/success",
                        element: <LoginSuccessPage />
                    },
                    {
                        path: "logout",
                        element: <LogoutPage />
                    }
                ]
            },
            {
                element: <PrivateRoute />,
                children: [
                    {
                        path: "app",
                        element: <AppLayout />,
                        children: [
                            {
                                index: true,
                                element: <MainPage />
                            },
                            {
                                path: "room",
                                element: <RoomPage />
                            },
                            {
                                path: "library",
                                element: <LibraryPage />
                            },
                            {
                                path: "playlists",
                                children: [
                                    {
                                        index: true,
                                        element: <PlaylistsPage />
                                    },
                                    {
                                        path: ":id",
                                        element: <PlaylistPage />
                                    }
                                ]
                            },
                            {
                                path: "profile",
                                element: <ProfilePage />
                            }
                        ]
                    }
                ]
            }
        ]
    }
]);