; jpackage admin.taghelpers
; jclass BasicTextEmailHelperFactory extends Object implements TagHelperFactoryInterface
Global BasicTextEmailHelperFactory__sinit% = 0
Global BasicTextEmailHelperFactory__sv_CLASSNAME% = 0
Function BasicTextEmailHelperFactory__sget_CLASSNAME%()
    BasicTextEmailHelperFactory__clinit()
    Return BasicTextEmailHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function BasicTextEmailHelperFactory__sset_CLASSNAME%(v%)
    BasicTextEmailHelperFactory__clinit()
    BasicTextEmailHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global BasicTextEmailHelperFactory__sv_FACTORYNAME% = 0
Function BasicTextEmailHelperFactory__sget_FACTORYNAME%()
    BasicTextEmailHelperFactory__clinit()
    Return BasicTextEmailHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function BasicTextEmailHelperFactory__sset_FACTORYNAME%(v%)
    BasicTextEmailHelperFactory__clinit()
    BasicTextEmailHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function BasicTextEmailHelperFactory__clinit%()
    If (BasicTextEmailHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicTextEmailHelperFactory__sinit = 1
    Object__clinit()
    BasicTextEmailHelperFactory__sv_CLASSNAME = jr_str(jls_75afbb2963b16ed0)
    BasicTextEmailHelperFactory__sv_FACTORYNAME = jr_str(jls_fa9d75559e2c9615)
    Return 0
    Return 0
End Function
Function BasicTextEmailHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicTextEmailHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextEmailHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicTextEmailHelperFactory__new_0%()
    Local this%
    BasicTextEmailHelperFactory__clinit()
    this = jnew(jcid_BasicTextEmailHelperFactory, jsize_BasicTextEmailHelperFactory)
    BasicTextEmailHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTextEmailHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(BasicTextEmailHelperFactory__uget_FACTORYNAME(this), BasicTextEmailHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_75afbb2963b16ed0 "admin.taghelpers.BasicTextEmailHelper"
; jstr jls_fa9d75559e2c9615 "BasicTextEmailHelperFactory"

