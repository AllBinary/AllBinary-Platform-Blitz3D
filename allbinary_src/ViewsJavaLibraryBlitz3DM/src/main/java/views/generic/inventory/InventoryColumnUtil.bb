; jpackage views.generic.inventory
; jclass InventoryColumnUtil extends Object
; jfield InventoryColumnUtil logUtil basicItemData
Global InventoryColumnUtil__sinit% = 0
Global InventoryColumnUtil__sv_instance% = 0
Function InventoryColumnUtil__sget_instance%()
    InventoryColumnUtil__clinit()
    Return InventoryColumnUtil__sv_instance
    Return 0
End Function
Function InventoryColumnUtil__sset_instance%(v%)
    InventoryColumnUtil__clinit()
    InventoryColumnUtil__sv_instance = v
    Return v
    Return 0
End Function
Function InventoryColumnUtil__clinit%()
    If (InventoryColumnUtil__sinit <> 0) Then
        Return 0
    EndIf
    InventoryColumnUtil__sinit = 1
    Object__clinit()
    InventoryColumnUtil__sv_instance = InventoryColumnUtil__new_0()
    Return 0
    Return 0
End Function
Function InventoryColumnUtil__initFields%(this%)
    InventoryColumnUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryColumnUtil__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryColumnUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InventoryColumnUtil__initFields(this)
    Return 0
End Function
Function InventoryColumnUtil__new_0%()
    Local this%
    InventoryColumnUtil__clinit()
    this = jnew(jcid_InventoryColumnUtil, jsize_InventoryColumnUtil)
    InventoryColumnUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryColumnUtil__s_getInstance_0%()
    InventoryColumnUtil__clinit()
    Return InventoryColumnUtil__sget_instance()
    Return 0
    Return 0
End Function
Function InventoryColumnUtil__m_getColumnWhereLike_3__pOSS%(this%, p_inventoryEntity%, p_category%, p_column%)
    Local l_inventoryEntity%, l_category%, l_column%, l_keywords%, l_vectorOfHashMaps%, l_size%
    Local l_index%, jfirst_N71716%, l_hashMap%, l_categoryName%, jt_0%
    l_inventoryEntity = p_inventoryEntity
    l_category = p_category
    l_column = p_column
    jm_putF_3__hSOS(InventoryColumnUtil__uget_logUtil(this), jr_concat(jr_str(jls_6d22f47e3b8f1270), l_category), this, jr_str(jls_0ad68641d81af0f2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keywords = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vectorOfHashMaps = jm_getAllRows_0(l_inventoryEntity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vectorOfHashMaps)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71716 = 1
    Repeat
        If (Not jfirst_N71716) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71716 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_hashMap = jm_get_1__hI(l_vectorOfHashMaps, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryName = jm_get_1__hS(l_hashMap, jgetf_CATEGORY(InventoryColumnUtil__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_categoryName) = 0)
        If jt_0 Then
            jt_0 = (jm_startsWith_1__hS(l_categoryName, l_category) <> 0)
        EndIf
        If jt_0 Then
            jm_add_1__hU(l_keywords, jm_get_1__hS(l_hashMap, l_column))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_keywords
    Return 0
    Return 0
End Function
; jstr jls_0ad68641d81af0f2 "getKeywords"
; jstr jls_6d22f47e3b8f1270 "Start Category: "

