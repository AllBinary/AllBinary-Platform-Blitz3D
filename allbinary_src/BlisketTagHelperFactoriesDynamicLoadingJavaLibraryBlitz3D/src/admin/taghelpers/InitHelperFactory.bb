; jpackage admin.taghelpers
; jclass InitHelperFactory extends Object implements TagHelperFactoryInterface
Global InitHelperFactory__sinit% = 0
Global InitHelperFactory__sv_CLASSNAME% = 0
Function InitHelperFactory__sget_CLASSNAME%()
    InitHelperFactory__clinit()
    Return InitHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function InitHelperFactory__sset_CLASSNAME%(v%)
    InitHelperFactory__clinit()
    InitHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global InitHelperFactory__sv_FACTORYNAME% = 0
Function InitHelperFactory__sget_FACTORYNAME%()
    InitHelperFactory__clinit()
    Return InitHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function InitHelperFactory__sset_FACTORYNAME%(v%)
    InitHelperFactory__clinit()
    InitHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function InitHelperFactory__clinit%()
    If (InitHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    InitHelperFactory__sinit = 1
    Object__clinit()
    InitHelperFactory__sv_CLASSNAME = jr_str(jls_d0a9ac0db88dbc6d)
    InitHelperFactory__sv_FACTORYNAME = jr_str(jls_f127c09e9f3607df)
    Return 0
    Return 0
End Function
Function InitHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InitHelperFactory__new_0%()
    Local this%
    InitHelperFactory__clinit()
    this = jnew(jcid_InitHelperFactory, jsize_InitHelperFactory)
    InitHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(InitHelperFactory__uget_FACTORYNAME(this), InitHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_d0a9ac0db88dbc6d "admin.taghelpers.InitHelper"
; jstr jls_f127c09e9f3607df "InitHelperFactory"

