import { useEffect, useState } from 'react'
import { getValidationReport } from './services/api'

export default function App() {
  const [report, setReport] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const loadReport = async () => {
    setLoading(true)
    setError('')
    try {
      const data = await getValidationReport()
      setReport(data)
    } catch (err) {
      setError(err.response?.data?.message || 'Could not connect to the backend. Make sure Spring Boot is running on port 8080.')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => { loadReport() }, [])

  return (
    <main className="container">
      <header className="header">
        <div>
          <p className="eyebrow">DATA QUALITY CHECK</p>
          <h1>Lab Booking Validation</h1>
          <p className="subtitle">Review booking records and identify data mismatches.</p>
        </div>
        <button className="refresh" onClick={loadReport} disabled={loading}>↻ Refresh</button>
      </header>

      {loading && <div className="message">Loading booking records…</div>}

      {!loading && error && (
        <div className="error-panel">
          <strong>Unable to load report</strong>
          <p>{error}</p>
          <button onClick={loadReport}>Try again</button>
        </div>
      )}

      {!loading && !error && report && (
        <>
          <section className="stats">
            <article className="stat"><span>Total bookings</span><strong>{report.totalBookings}</strong></article>
            <article className="stat valid"><span>Valid bookings</span><strong>{report.validBookings}</strong></article>
            <article className="stat invalid"><span>Invalid bookings</span><strong>{report.invalidBookings}</strong></article>
          </section>

          <section className="table-card">
            <div className="table-heading">
              <div><h2>Validation report</h2><p>Each row represents one booking record.</p></div>
              <span className="count">{report.results.length} records</span>
            </div>
            <div className="table-wrap">
              <table>
                <thead>
                  <tr><th>Booking ID</th><th>Patient</th><th>Phone</th><th>Test</th><th>Date</th><th>Status</th><th>Mismatches</th></tr>
                </thead>
                <tbody>
                  {report.results.map((item, index) => (
                    <tr key={`${item.booking?.bookingId || 'missing'}-${index}`}>
                      <td className="booking-id">{item.booking?.bookingId || '—'}</td>
                      <td>{item.booking?.patientName || '—'}</td>
                      <td>{item.booking?.phoneNumber || '—'}</td>
                      <td>{item.booking?.testName || '—'}</td>
                      <td>{item.booking?.bookingDate || '—'}</td>
                      <td><span className={`status ${item.status.toLowerCase()}`}>{item.status}</span></td>
                      <td>{item.errors.length ? item.errors.join(', ') : '—'}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </section>
        </>
      )}
      <footer>Lab Booking Data Validation · Spring Boot + React</footer>
    </main>
  )
}
