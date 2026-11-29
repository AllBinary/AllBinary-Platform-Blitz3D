; jpackage admin.taghelpers
; jclass BasketHelperFactory extends Object implements TagHelperFactoryInterface
Global BasketHelperFactory__sinit% = 0
Global BasketHelperFactory__sv_CLASSNAME% = 0
Function BasketHelperFactory__sget_CLASSNAME%()
    BasketHelperFactory__clinit()
    Return BasketHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function BasketHelperFactory__sset_CLASSNAME%(v%)
    BasketHelperFactory__clinit()
    BasketHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global BasketHelperFactory__sv_FACTORYNAME% = 0
Function BasketHelperFactory__sget_FACTORYNAME%()
    BasketHelperFactory__clinit()
    Return BasketHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function BasketHelperFactory__sset_FACTORYNAME%(v%)
    BasketHelperFactory__clinit()
    BasketHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function BasketHelperFactory__clinit%()
    If (BasketHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasketHelperFactory__sinit = 1
    Object__clinit()
    BasketHelperFactory__sv_CLASSNAME = jr_str(jls_9298b1823675b1e8)
    BasketHelperFactory__sv_FACTORYNAME = jr_str(jls_1c049337172d6cc0)
    Return 0
    Return 0
End Function
Function BasketHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasketHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasketHelperFactory__new_0%()
    Local this%
    BasketHelperFactory__clinit()
    this = jnew(jcid_BasketHelperFactory, jsize_BasketHelperFactory)
    BasketHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasketHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(BasketHelperFactory__uget_FACTORYNAME(this), BasketHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_1c049337172d6cc0 "BasketHelperFactory"
; jstr jls_9298b1823675b1e8 "admin.taghelpers.BasketHelper"

