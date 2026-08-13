import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { deleteResource, getResource } from "../services/resourceService";
import PageHeader from "./PageHeader";
import Alert from "./Alert";

export default function CrudPage({ resource, title, subtitle, columns, renderRow, addPath }) {
  const navigate = useNavigate();
  const [items,setItems]=useState([]); const [loading,setLoading]=useState(true); const [error,setError]=useState("");
  const load=async()=>{try{setLoading(true);setError("");const r=await getResource(resource);setItems(r.data||[]);}catch(e){setError(e.response?.data?.message||`Unable to load ${title}.`);}finally{setLoading(false);}};
  useEffect(()=>{load();},[]);
  const remove=async(id)=>{if(!window.confirm(`Delete this ${title.slice(0,-1).toLowerCase()}?`))return;try{await deleteResource(resource,id);await load();}catch(e){setError(e.response?.data?.message||`Unable to delete ${title}.`);}};
  return <><PageHeader title={title} subtitle={subtitle} action={<button className="btn btn-primary" onClick={()=>navigate(addPath)}>+ Add {title.slice(0,-1)}</button>}/><Alert>{error}</Alert>{loading?<div className="text-center p-5">Loading...</div>:<div className="card border-0 shadow-sm"><div className="card-body table-responsive"><div className="d-flex justify-content-between mb-3"><h5>{title} List</h5><button className="btn btn-outline-primary btn-sm" onClick={load}>Refresh</button></div><table className="table table-hover align-middle"><thead><tr>{columns.map(c=><th key={c.key}>{c.label}</th>)}<th>Actions</th></tr></thead><tbody>{items.length===0?<tr><td colSpan={columns.length+1} className="text-center py-4">No records found.</td></tr>:items.map(item=><tr key={item.id}>{renderRow(item)}<td><button className="btn btn-sm btn-outline-primary me-2" onClick={()=>navigate(`${addPath.replace('/add','')}/edit/${item.id}`)}>Edit</button><button className="btn btn-sm btn-outline-danger" onClick={()=>remove(item.id)}>Delete</button></td></tr>)}</tbody></table></div></div>}</>;
}
