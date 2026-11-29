; jpackage taghelpers.transform.info
; jclass TransformInfoHelperFactory extends Object implements TagHelperFactoryInterface
Global TransformInfoHelperFactory__sinit% = 0
Global TransformInfoHelperFactory__sv_CLASSNAME% = 0
Function TransformInfoHelperFactory__sget_CLASSNAME%()
    TransformInfoHelperFactory__clinit()
    Return TransformInfoHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function TransformInfoHelperFactory__sset_CLASSNAME%(v%)
    TransformInfoHelperFactory__clinit()
    TransformInfoHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global TransformInfoHelperFactory__sv_FACTORYNAME% = 0
Function TransformInfoHelperFactory__sget_FACTORYNAME%()
    TransformInfoHelperFactory__clinit()
    Return TransformInfoHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function TransformInfoHelperFactory__sset_FACTORYNAME%(v%)
    TransformInfoHelperFactory__clinit()
    TransformInfoHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function TransformInfoHelperFactory__clinit%()
    If (TransformInfoHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHelperFactory__sinit = 1
    Object__clinit()
    TransformInfoHelperFactory__sv_CLASSNAME = jr_str(jls_1eca99a6869ec0b0)
    TransformInfoHelperFactory__sv_FACTORYNAME = jr_str(jls_75dc88c9582c7a11)
    Return 0
    Return 0
End Function
Function TransformInfoHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoHelperFactory__new_0%()
    Local this%
    TransformInfoHelperFactory__clinit()
    this = jnew(jcid_TransformInfoHelperFactory, jsize_TransformInfoHelperFactory)
    TransformInfoHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(TransformInfoHelperFactory__uget_FACTORYNAME(this), TransformInfoHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_1eca99a6869ec0b0 "taghelpers.transform.info.TransformInfoHelper"
; jstr jls_75dc88c9582c7a11 "TransformInfoHelperFactory"

