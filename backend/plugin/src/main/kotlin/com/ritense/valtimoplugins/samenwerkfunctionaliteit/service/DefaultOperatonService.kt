package com.ritense.valtimoplugins.samenwerkfunctionaliteit.service

import com.ritense.valtimo.contract.json.LegacyJsonNodes
import org.operaton.bpm.engine.delegate.DelegateExecution
import org.springframework.stereotype.Service
import tools.jackson.databind.JsonNode
import tools.jackson.databind.ObjectMapper

@Service
class DefaultOperatonService(
    private val objectMapper: ObjectMapper,
) : OperatonService {
    override fun <T> saveToOperaton(
        execution: DelegateExecution,
        resultPvName: String,
        result: T,
    ) {
        val resultToJson = objectMapper.valueToTree<JsonNode>(result)
        execution.setVariable(resultPvName, LegacyJsonNodes.toJackson2(resultToJson))
    }
}
