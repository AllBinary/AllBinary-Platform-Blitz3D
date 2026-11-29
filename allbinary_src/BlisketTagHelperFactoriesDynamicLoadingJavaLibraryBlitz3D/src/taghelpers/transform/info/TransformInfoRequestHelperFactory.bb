; jpackage taghelpers.transform.info
; jclass TransformInfoRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global TransformInfoRequestHelperFactory__sinit% = 0
Global TransformInfoRequestHelperFactory__sv_CLASSNAME% = 0
Function TransformInfoRequestHelperFactory__sget_CLASSNAME%()
    TransformInfoRequestHelperFactory__clinit()
    Return TransformInfoRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function TransformInfoRequestHelperFactory__sset_CLASSNAME%(v%)
    TransformInfoRequestHelperFactory__clinit()
    TransformInfoRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global TransformInfoRequestHelperFactory__sv_FACTORYNAME% = 0
Function TransformInfoRequestHelperFactory__sget_FACTORYNAME%()
    TransformInfoRequestHelperFactory__clinit()
    Return TransformInfoRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function TransformInfoRequestHelperFactory__sset_FACTORYNAME%(v%)
    TransformInfoRequestHelperFactory__clinit()
    TransformInfoRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function TransformInfoRequestHelperFactory__clinit%()
    If (TransformInfoRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoRequestHelperFactory__sinit = 1
    Object__clinit()
    TransformInfoRequestHelperFactory__sv_CLASSNAME = jr_str(jls_a3e1bc9d015e4e16)
    TransformInfoRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_3c234040de8f4da2)
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelperFactory__new_0%()
    Local this%
    TransformInfoRequestHelperFactory__clinit()
    this = jnew(jcid_TransformInfoRequestHelperFactory, jsize_TransformInfoRequestHelperFactory)
    TransformInfoRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(TransformInfoRequestHelperFactory__uget_FACTORYNAME(this), TransformInfoRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_3c234040de8f4da2 "TransformInfoRequestHelperFactory"
; jstr jls_a3e1bc9d015e4e16 "taghelpers.transform.info.TransformInfoRequestHelper"

