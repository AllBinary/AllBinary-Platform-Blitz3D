; jpackage admin.taghelpers
; jclass UpdateOrderHelperFactory extends Object implements TagHelperFactoryInterface
Global UpdateOrderHelperFactory__sinit% = 0
Global UpdateOrderHelperFactory__sv_CLASSNAME% = 0
Function UpdateOrderHelperFactory__sget_CLASSNAME%()
    UpdateOrderHelperFactory__clinit()
    Return UpdateOrderHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function UpdateOrderHelperFactory__sset_CLASSNAME%(v%)
    UpdateOrderHelperFactory__clinit()
    UpdateOrderHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global UpdateOrderHelperFactory__sv_FACTORYNAME% = 0
Function UpdateOrderHelperFactory__sget_FACTORYNAME%()
    UpdateOrderHelperFactory__clinit()
    Return UpdateOrderHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function UpdateOrderHelperFactory__sset_FACTORYNAME%(v%)
    UpdateOrderHelperFactory__clinit()
    UpdateOrderHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function UpdateOrderHelperFactory__clinit%()
    If (UpdateOrderHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelperFactory__sinit = 1
    Object__clinit()
    UpdateOrderHelperFactory__sv_CLASSNAME = jr_str(jls_5547bcc8c895cad5)
    UpdateOrderHelperFactory__sv_FACTORYNAME = jr_str(jls_e9df85b82067d6d5)
    Return 0
    Return 0
End Function
Function UpdateOrderHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpdateOrderHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function UpdateOrderHelperFactory__new_0%()
    Local this%
    UpdateOrderHelperFactory__clinit()
    this = jnew(jcid_UpdateOrderHelperFactory, jsize_UpdateOrderHelperFactory)
    UpdateOrderHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpdateOrderHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(UpdateOrderHelperFactory__uget_FACTORYNAME(this), UpdateOrderHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_5547bcc8c895cad5 "admin.taghelpers.UpdateOrderHelper"
; jstr jls_e9df85b82067d6d5 "UpdateOrderHelperFactory"

