import api from './index'

export function getOrders(userId) {
  const params = userId ? { userId } : {}
  return api.get('/orders', { params })
}

export function getOrder(id) {
  return api.get(`/orders/${id}`)
}

export function createOrder(data) {
  return api.post('/orders', data)
}

export function updateOrder(id, data) {
  return api.put(`/orders/${id}`, data)
}

export function deleteOrder(id) {
  return api.delete(`/orders/${id}`)
}

export function shipOrder(id, username) {
  return api.put(`/orders/${id}/ship`, null, { params: { username } })
}
