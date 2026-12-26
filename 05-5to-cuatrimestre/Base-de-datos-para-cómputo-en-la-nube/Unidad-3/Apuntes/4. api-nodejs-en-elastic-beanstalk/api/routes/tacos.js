import express from 'express'
import { getTacos, getTaco, saveTaco, updateTaco, deleteTaco } from '../controllers/tacos.controller.js'

export const router = express.Router()

router.get('/', getTacos)
router.get('/:id', getTaco)
router.post('/', saveTaco)
router.put('/:id', updateTaco)
router.delete('/:id', deleteTaco)
