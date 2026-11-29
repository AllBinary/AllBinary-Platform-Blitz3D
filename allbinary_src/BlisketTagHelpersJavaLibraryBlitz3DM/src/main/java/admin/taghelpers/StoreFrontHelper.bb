; jpackage admin.taghelpers
; jclass StoreFrontHelper extends TagHelper
; jfield StoreFrontHelper storeFrontInterface currentLocation currentHomeLocation
Global StoreFrontHelper__sinit% = 0
Function StoreFrontHelper__clinit%()
    If (StoreFrontHelper__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_storeName%, l_stringUtil%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontHelper__initFields(this)
    l_storeName = jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        StoreFrontHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
        StoreFrontHelper__uset_currentLocation(this, jm_all_1__hS(Replace__new_2(jgetf_SPACE(CommonSeps__s_getInstance_0()), jr_str(jls_f82ad67405db06e9)), jr_concat(jm_getCurrentHostName_0(StoreFrontHelper__uget_storeFrontInterface(this)), jm_getCurrentHostNamePath_0(StoreFrontHelper__uget_storeFrontInterface(this)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        StoreFrontHelper__uset_currentHomeLocation(this, jm_all_1__hS(Replace__new_2(jgetf_SPACE(CommonSeps__s_getInstance_0()), jr_str(jls_f82ad67405db06e9)), jr_concat(jm_getCurrentHomeHostName_0(StoreFrontHelper__uget_storeFrontInterface(this)), jm_getCurrentHomeHostNamePath_0(StoreFrontHelper__uget_storeFrontInterface(this)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        StoreFrontHelper__uset_storeFrontInterface(this, StoreFront__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        StoreFrontHelper__uset_currentLocation(this, jgetf_EMPTY_STRING(l_stringUtil))
        StoreFrontHelper__uset_currentHomeLocation(this, jgetf_EMPTY_STRING(l_stringUtil))
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    StoreFrontHelper__clinit()
    this = jnew(jcid_StoreFrontHelper, jsize_StoreFrontHelper)
    StoreFrontHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontHelper__m_getCurrentLocation_0%(this%)
    Return StoreFrontHelper__uget_currentLocation(this)
    Return 0
    Return 0
End Function
Function StoreFrontHelper__m_getCurrentHomeLocation_0%(this%)
    Return StoreFrontHelper__uget_currentHomeLocation(this)
    Return 0
    Return 0
End Function
; jstr jls_f82ad67405db06e9 "%20"

