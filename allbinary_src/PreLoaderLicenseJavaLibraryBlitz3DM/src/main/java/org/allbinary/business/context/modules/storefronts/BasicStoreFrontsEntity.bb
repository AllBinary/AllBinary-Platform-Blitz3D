; jpackage org.allbinary.business.context.modules.storefronts
; jclass BasicStoreFrontsEntity extends InitSql
; jfield BasicStoreFrontsEntity logUtil tableName
Global BasicStoreFrontsEntity__sinit% = 0
Function BasicStoreFrontsEntity__clinit%()
    If (BasicStoreFrontsEntity__sinit <> 0) Then
        Return 0
    EndIf
    BasicStoreFrontsEntity__sinit = 1
    InitSql__clinit()
    Return 0
    Return 0
End Function
Function BasicStoreFrontsEntity__initFields%(this%)
    BasicStoreFrontsEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFrontsEntity__uset_tableName(this, jr_str(jls_8b035a2a843122c6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicStoreFrontsEntity__init_0%(this%)
    InitSql__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFrontsEntity__initFields(this)
    jm_setTable_1__hS(this, BasicStoreFrontsEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicStoreFrontsEntity__new_0%()
    Local this%
    BasicStoreFrontsEntity__clinit()
    this = jnew(jcid_BasicStoreFrontsEntity, jsize_BasicStoreFrontsEntity)
    BasicStoreFrontsEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicStoreFrontsEntity__m_getStoreFrontInterface_1__pS%(this%, p_name%)
    Local l_name%, l_keysAndValues%, l_storeHashMap%
    l_name = p_name
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeHashMap = InitSql__m_getRow_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeHashMap = 0) Then
        jthrow(Exception__new_1(jr_concat(jr_str(jls_f61cb119e1f0c604), l_name)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(BasicStoreFrontsEntity__uget_logUtil(this), jr_concat(jr_str(jls_78bfd59bf8735d98), jm_toString_0(l_storeHashMap)), this, jr_str(jls_f4e6cec146a4f637))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BasicStoreFront__new_1(l_storeHashMap)
    Return 0
    Return 0
End Function
; jstr jls_78bfd59bf8735d98 "StoreFront: "
; jstr jls_8b035a2a843122c6 "storefronts"
; jstr jls_f4e6cec146a4f637 "getStore()"
; jstr jls_f61cb119e1f0c604 "No Such Store: "

