export default function PageHeader({ title, subtitle, action }) {
  return <div className="page-heading"><div><h2>{title}</h2>{subtitle && <p className="text-muted mb-0">{subtitle}</p>}</div>{action}</div>;
}
