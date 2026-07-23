import React, { useEffect, useState } from 'react'
import axios from 'axios'
import { Link, useParams } from 'react-router-dom'

function Home() {
    const [user,setUser]=useState([])
    const {id}=useParams()
    useEffect(()=>{
       loadUser()
    },[])
    const loadUser=async()=>{
        const result= await axios.get("http://localhost:8080/users")
        setUser(result.data)
    }

    const delteUser= async (id)=>{
      await axios.delete(`http://localhost:8080/user/${id}`)
      loadUser()
    }

  return (
    <div className='container'>
      <div className='py-4'>
        <table className="table border shadow">
  <thead>
    <tr>
      <th scope="col">S.no</th>
      <th scope="col">Name</th>
      <th scope="col">UserName</th>
      <th scope="col">Email</th>
      <th scope="col">Action</th>
    </tr>
  </thead>
  <tbody>
    {
        user.map((user,index)=>(
    <tr key={user.id}>
      <th scope="row" key={index}>{index+1}</th>
      <td>{user.name}</td>
      <td>{user.userName}</td>
      <td>{user.email}</td>
      <td>
        <Link to={`/viewUser/${user.id}`} className='btn btn-primary mx-2' >View</Link>
        <Link to={`/editUser/${user.id}`} className='btn btn-outline-primary mx-2'>Edit</Link>
        <button className='btn btn-danger mx-2' onClick={()=>delteUser(user.id)}>Delete</button>
      
      </td>
    </tr>
        ))
    }
    
    
  </tbody>
</table>
      </div>
    </div>
  )
}

export default Home
