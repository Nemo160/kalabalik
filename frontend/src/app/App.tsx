import { Route, Routes } from 'react-router'
import { HelloPage } from '../pages/HelloPage'

export default function App() {
  return (
    <Routes>
      <Route index element={<HelloPage />} />
      <Route path="*" element={<p>Page not found.</p>} />
    </Routes>
  )
}
