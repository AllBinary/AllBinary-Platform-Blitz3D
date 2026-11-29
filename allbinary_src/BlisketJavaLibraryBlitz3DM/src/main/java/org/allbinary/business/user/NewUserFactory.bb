; jpackage org.allbinary.business.user
; jclass NewUserFactory extends Object
Global NewUserFactory__sinit% = 0
Function NewUserFactory__clinit%()
    If (NewUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    NewUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NewUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NewUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NewUserFactory__new_0%()
    Local this%
    NewUserFactory__clinit()
    this = jnew(jcid_NewUserFactory, jsize_NewUserFactory)
    NewUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewUserFactory__s_getInstance_0%()
    NewUserFactory__clinit()
    Return User__new_0()
    Return 0
    Return 0
End Function
Function NewUserFactory__s_getInstance_1__pO%(p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%, l_httpServletRequest%, l_hashMap%
    Local l_role%
    NewUserFactory__clinit()
    l_transformInfoInterface = p_transformInfoInterface
    l_httpTransformInfoInterface = l_transformInfoInterface
    l_httpServletRequest = jm_getRequest_0(jm_getPageContext_0(l_httpTransformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(RequestParams__new_1(l_httpServletRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_role = jm_get_1__hS(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_toString_0(UserRoleData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jm_toString_0(UserRoleData__sget_NAME()), l_role)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CreateUserFactory__s_getInstance_1__hO(l_hashMap)
    Return 0
    Return 0
End Function
Function NewUserFactory__s_getInstance_2__pOO%(p_httpServletRequest%, p_propertiesHashMap%)
    Local l_httpServletRequest%, l_propertiesHashMap%, l_requestHashMap%, l_roleString%
    NewUserFactory__clinit()
    l_httpServletRequest = p_httpServletRequest
    l_propertiesHashMap = p_propertiesHashMap
    If (l_propertiesHashMap <> 0) Then
        l_requestHashMap = jm_toHashMap_0(RequestParams__new_1(l_httpServletRequest))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_roleString = jm_get_1__hS(l_propertiesHashMap, jm_toString_0(UserRoleData__sget_NAME()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_requestHashMap, jm_toString_0(UserRoleData__sget_NAME()), l_roleString)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return CreateUserFactory__s_getInstance_1__hO(l_requestHashMap)
    Else
        jthrow(Exception__new_1(jr_str(jls_aa965fa5a964a836)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_aa965fa5a964a836 "Null HashMap"

