export default function Alert({ type="danger", children, onClose }) {
  if (!children) return null;
  return <div className={`alert alert-${type} d-flex justify-content-between align-items-center`}><span>{children}</span>{onClose && <button className="btn-close" onClick={onClose} />}</div>;
}
