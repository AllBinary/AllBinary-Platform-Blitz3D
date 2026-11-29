; jpackage admin.taghelpers
; jclass CustomLoaderHelperFactory extends Object implements TagHelperFactoryInterface
Global CustomLoaderHelperFactory__sinit% = 0
Global CustomLoaderHelperFactory__sv_CLASSNAME% = 0
Function CustomLoaderHelperFactory__sget_CLASSNAME%()
    CustomLoaderHelperFactory__clinit()
    Return CustomLoaderHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function CustomLoaderHelperFactory__sset_CLASSNAME%(v%)
    CustomLoaderHelperFactory__clinit()
    CustomLoaderHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global CustomLoaderHelperFactory__sv_FACTORYNAME% = 0
Function CustomLoaderHelperFactory__sget_FACTORYNAME%()
    CustomLoaderHelperFactory__clinit()
    Return CustomLoaderHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function CustomLoaderHelperFactory__sset_FACTORYNAME%(v%)
    CustomLoaderHelperFactory__clinit()
    CustomLoaderHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function CustomLoaderHelperFactory__clinit%()
    If (CustomLoaderHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomLoaderHelperFactory__sinit = 1
    Object__clinit()
    CustomLoaderHelperFactory__sv_CLASSNAME = jr_str(jls_2f644f88bf82fd3a)
    CustomLoaderHelperFactory__sv_FACTORYNAME = jr_str(jls_1abec523b15b3ce0)
    Return 0
    Return 0
End Function
Function CustomLoaderHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomLoaderHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomLoaderHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CustomLoaderHelperFactory__new_0%()
    Local this%
    CustomLoaderHelperFactory__clinit()
    this = jnew(jcid_CustomLoaderHelperFactory, jsize_CustomLoaderHelperFactory)
    CustomLoaderHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomLoaderHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_abeClientInformation%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    l_abeClientInformation = ServiceClientInformationInterfaceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HelperFactory__s_getInstance_5__hOSSOO(l_abeClientInformation, CustomLoaderHelperFactory__uget_FACTORYNAME(this), CustomLoaderHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
Function CustomLoaderHelperFactory__m_getInstance_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    Return HelperFactory__s_getInstance_3__hOSS(l_abeClientInformation, CustomLoaderHelperFactory__uget_FACTORYNAME(this), CustomLoaderHelperFactory__sget_CLASSNAME())
    Return 0
    Return 0
End Function
; jstr jls_1abec523b15b3ce0 "CustomLoaderHelperFactory"
; jstr jls_2f644f88bf82fd3a "admin.taghelpers.CustomLoaderHelper"

