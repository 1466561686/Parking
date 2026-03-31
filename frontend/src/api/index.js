import { get, post } from '../core/request'

export const login = (data) => {
  return post('/v1/user/login', data)
}

export const getDashboard = () => {
  return get('/dashboard')
}

export const getParkingMap = () => {
  return get('/parking-map')
}

export const getReports = () => {
  return get('/reports')
}

export const getCashierOverview = () => {
  return get('/cashier/overview')
}

export const createManualRelease = (data) => {
  return post('/cashier/manual-release', data)
}

export const getParkingRecords = (params) => {
  return get('/parking-records', params)
}

export const getMembers = () => {
  return get('/members')
}

export const renewMember = (data) => {
  return post('/members/renew', data)
}

export const getPaymentOrder = (token) => {
  return get(`/payment/order/${token}`)
}

export const payOrder = (data) => {
  return post('/payment/pay', data)
}
