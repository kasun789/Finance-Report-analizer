import { NavLink } from "react-router-dom"

function Sidebar() {
  
  return (
    <div className="d-flex flex-column flex-shrink-0 p-3 text-bg-dark"
         style={{ width: "250px", height: "100vh",  position: "fixed", top: 0, left: 0  }}>
      <NavLink to="/" className="d-flex align-items-center mb-3 mb-md-0 me-md-auto text-white text-decoration-none">
        <i className="bi bi-speedometer2 fs-4 me-2"></i>
        <span className="fs-4">FRA</span>
      </NavLink>
      <hr />

      <ul className="nav nav-pills flex-column mb-auto">
        <li className="nav-item">
          <NavLink to="/" className={({ isActive }) => 
            `nav-link text-white ${isActive ? "active": ""}`}>
            <i className="bi bi-house me-2"></i>
            Home
          </NavLink>
        </li>

        <li className="nav-item">
          <NavLink to="/reports" className={({ isActive }) => 
            `nav-link text-white ${isActive ? "active": ""}`}
            >
            <i className="bi bi-graph-up me-2"></i>
            Reports
          </NavLink>
        </li>

        <li className="nav-item">
          <NavLink to="/upload-report" className={({ isActive }) => 
            `nav-link text-white ${isActive ? "active": ""}`}
            >
            <i className="bi bi-table me-2"></i>
            Report Upload
          </NavLink>
        </li>

        <li className="nav-item">
          <NavLink to="/settings" className={({ isActive }) => 
            `nav-link text-white ${isActive ? "active": ""}`}
            >
            <i className="bi bi-gear me-2"></i>
            Settings
          </NavLink>
        </li>
      </ul>

      <hr />
      <div className="dropdown">
        <a href="#" className="d-flex align-items-center text-white text-decoration-none dropdown-toggle"
           data-bs-toggle="dropdown">
          <img src="https://cdn-icons-png.flaticon.com/512/149/149071.png" alt="" width="32" height="32" className="rounded-circle me-2"/>
          <strong>User</strong>
        </a>
        <ul className="dropdown-menu dropdown-menu-dark text-small shadow">
          <li><a className="dropdown-item" href="#">Settings</a></li>
          <li><a className="dropdown-item" href="#">Profile</a></li>
          <li><hr className="dropdown-divider"/></li>
          <li><a className="dropdown-item" href="#">Logout</a></li>
        </ul>
      </div>
    </div>
  )
}

export default Sidebar
