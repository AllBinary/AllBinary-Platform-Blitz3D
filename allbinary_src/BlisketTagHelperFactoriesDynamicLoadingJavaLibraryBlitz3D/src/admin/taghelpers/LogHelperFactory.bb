; jpackage admin.taghelpers
; jclass LogHelperFactory extends Object implements TagHelperFactoryInterface
Global LogHelperFactory__sinit% = 0
Global LogHelperFactory__sv_CLASSNAME% = 0
Function LogHelperFactory__sget_CLASSNAME%()
    LogHelperFactory__clinit()
    Return LogHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function LogHelperFactory__sset_CLASSNAME%(v%)
    LogHelperFactory__clinit()
    LogHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global LogHelperFactory__sv_FACTORYNAME% = 0
Function LogHelperFactory__sget_FACTORYNAME%()
    LogHelperFactory__clinit()
    Return LogHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function LogHelperFactory__sset_FACTORYNAME%(v%)
    LogHelperFactory__clinit()
    LogHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function LogHelperFactory__clinit%()
    If (LogHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    LogHelperFactory__sinit = 1
    Object__clinit()
    LogHelperFactory__sv_CLASSNAME = jr_str(jls_0b0a6661d03e21b5)
    LogHelperFactory__sv_FACTORYNAME = jr_str(jls_791a7e2715c4dc2d)
    Return 0
    Return 0
End Function
Function LogHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function LogHelperFactory__new_0%()
    Local this%
    LogHelperFactory__clinit()
    this = jnew(jcid_LogHelperFactory, jsize_LogHelperFactory)
    LogHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(LogHelperFactory__uget_FACTORYNAME(this), LogHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_0b0a6661d03e21b5 "admin.taghelpers.LogHelper"
; jstr jls_791a7e2715c4dc2d "LogelperFactory"

