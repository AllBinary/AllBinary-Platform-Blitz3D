; jpackage admin.taghelpers
; jclass QuoteHelperFactory extends Object implements TagHelperFactoryInterface
Global QuoteHelperFactory__sinit% = 0
Global QuoteHelperFactory__sv_CLASSNAME% = 0
Function QuoteHelperFactory__sget_CLASSNAME%()
    QuoteHelperFactory__clinit()
    Return QuoteHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function QuoteHelperFactory__sset_CLASSNAME%(v%)
    QuoteHelperFactory__clinit()
    QuoteHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global QuoteHelperFactory__sv_FACTORYNAME% = 0
Function QuoteHelperFactory__sget_FACTORYNAME%()
    QuoteHelperFactory__clinit()
    Return QuoteHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function QuoteHelperFactory__sset_FACTORYNAME%(v%)
    QuoteHelperFactory__clinit()
    QuoteHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function QuoteHelperFactory__clinit%()
    If (QuoteHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    QuoteHelperFactory__sinit = 1
    Object__clinit()
    QuoteHelperFactory__sv_CLASSNAME = jr_str(jls_8463f46152364d7c)
    QuoteHelperFactory__sv_FACTORYNAME = jr_str(jls_ebc000c800b9ef2c)
    Return 0
    Return 0
End Function
Function QuoteHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function QuoteHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function QuoteHelperFactory__new_0%()
    Local this%
    QuoteHelperFactory__clinit()
    this = jnew(jcid_QuoteHelperFactory, jsize_QuoteHelperFactory)
    QuoteHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function QuoteHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(QuoteHelperFactory__uget_FACTORYNAME(this), QuoteHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_8463f46152364d7c "admin.taghelpers.QuoteHelper"
; jstr jls_ebc000c800b9ef2c "QuoteHelperFactory"

