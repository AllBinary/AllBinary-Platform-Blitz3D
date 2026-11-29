; jpackage taghelpers
; jclass ValidatedViewHelperFactory extends Object implements TagHelperFactoryInterface
Global ValidatedViewHelperFactory__sinit% = 0
Global ValidatedViewHelperFactory__sv_CLASSNAME% = 0
Function ValidatedViewHelperFactory__sget_CLASSNAME%()
    ValidatedViewHelperFactory__clinit()
    Return ValidatedViewHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function ValidatedViewHelperFactory__sset_CLASSNAME%(v%)
    ValidatedViewHelperFactory__clinit()
    ValidatedViewHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global ValidatedViewHelperFactory__sv_FACTORYNAME% = 0
Function ValidatedViewHelperFactory__sget_FACTORYNAME%()
    ValidatedViewHelperFactory__clinit()
    Return ValidatedViewHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function ValidatedViewHelperFactory__sset_FACTORYNAME%(v%)
    ValidatedViewHelperFactory__clinit()
    ValidatedViewHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function ValidatedViewHelperFactory__clinit%()
    If (ValidatedViewHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    ValidatedViewHelperFactory__sinit = 1
    Object__clinit()
    ValidatedViewHelperFactory__sv_CLASSNAME = jr_str(jls_f7844b49e103e0bc)
    ValidatedViewHelperFactory__sv_FACTORYNAME = jr_str(jls_c4ae645172d9fc84)
    Return 0
    Return 0
End Function
Function ValidatedViewHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ValidatedViewHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidatedViewHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ValidatedViewHelperFactory__new_0%()
    Local this%
    ValidatedViewHelperFactory__clinit()
    this = jnew(jcid_ValidatedViewHelperFactory, jsize_ValidatedViewHelperFactory)
    ValidatedViewHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidatedViewHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(ValidatedViewHelperFactory__uget_FACTORYNAME(this), ValidatedViewHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_c4ae645172d9fc84 "taghelpers.ValidationViewHelperFactory"
; jstr jls_f7844b49e103e0bc "taghelpers.ValidationViewHelper"

