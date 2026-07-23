import React from "react";
import { Link } from "react-router-dom";

function Navbar() {
  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark">
      <div className="container-fluid">
        <Link className="navbar-brand" to={"/"}>
          Navbar
        </Link>

        

       <Link className="btn btn-outline-light" to="/addUser">Add User</Link>
      </div>
    </nav>
  );
}

export default Navbar;