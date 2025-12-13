import { createBrowserRouter } from "react-router-dom";
import App from "../App";
import Reports from "../pages/Reports";
import MainLayout from "../layouts/MainLayout";
import Upload from "../pages/Upload";

export const router = createBrowserRouter([
    {
        path: "/",
        element: <MainLayout />,
        children: [
            { index: true, element: <App /> },
            { path: "reports", element: <Reports /> },
            { path: "upload-report", element: <Upload /> },
        ]
    }
]);