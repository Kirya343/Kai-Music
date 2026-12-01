import ReactDOM from "react-dom/client";
import { RouterProvider } from "react-router-dom";
import "@/css/main.scss";
import { GlobalProviders } from "./GlobalProviders";
import { router } from "./router"

ReactDOM.createRoot(document.getElementById("root")!).render(

    //<React.StrictMode> для разработки, добавляет двойной вызов функций
    
    <GlobalProviders>
        <RouterProvider router={router} />
    </GlobalProviders>
);