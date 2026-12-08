import axios from 'axios'

const API_URL = 'http://localhost:8080/api/bookings/validate'

export const getValidationReport = async () => {
  const response = await axios.get(API_URL)
  return response.data
}
