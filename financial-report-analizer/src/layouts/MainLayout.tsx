import { Outlet } from "react-router-dom"
import Sidebar from "../components/sidebar/Sidebar"

const MainLayout = () => {
    return (
        <div className="d-flex">
            <Sidebar />

            <div className="p-4" style={{flex: 1}}>
                <Outlet />
            </div>
        </div>
    )
}

export default MainLayout;