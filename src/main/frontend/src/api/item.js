import api from './index'

export function getItems(productId) {
  const params = productId ? { productId } : {}
  return api.get('/items', { params })
}

export function getItem(id) {
  return api.get(`/items/${id}`)
}

export function createItem(data) {
  return api.post('/items', data)
}

export function updateItem(id, data) {
  return api.put(`/items/${id}`, data)
}

export function deleteItem(id) {
  return api.delete(`/items/${id}`)
}

export function toggleItemStatus(id) {
  return api.put(`/items/${id}/status`)
}
