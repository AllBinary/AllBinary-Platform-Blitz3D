; jpackage admin.taghelpers
; jclass CustomItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global CustomItemsHelperFactory__sinit% = 0
Global CustomItemsHelperFactory__sv_CLASSNAME% = 0
Function CustomItemsHelperFactory__sget_CLASSNAME%()
    CustomItemsHelperFactory__clinit()
    Return CustomItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function CustomItemsHelperFactory__sset_CLASSNAME%(v%)
    CustomItemsHelperFactory__clinit()
    CustomItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global CustomItemsHelperFactory__sv_FACTORYNAME% = 0
Function CustomItemsHelperFactory__sget_FACTORYNAME%()
    CustomItemsHelperFactory__clinit()
    Return CustomItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function CustomItemsHelperFactory__sset_FACTORYNAME%(v%)
    CustomItemsHelperFactory__clinit()
    CustomItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function CustomItemsHelperFactory__clinit%()
    If (CustomItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemsHelperFactory__sinit = 1
    Object__clinit()
    CustomItemsHelperFactory__sv_CLASSNAME = jr_str(jls_4ed0773dd2eac224)
    CustomItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_7f5b707b76b46687)
    Return 0
    Return 0
End Function
Function CustomItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CustomItemsHelperFactory__new_0%()
    Local this%
    CustomItemsHelperFactory__clinit()
    this = jnew(jcid_CustomItemsHelperFactory, jsize_CustomItemsHelperFactory)
    CustomItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(CustomItemsHelperFactory__uget_FACTORYNAME(this), CustomItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_4ed0773dd2eac224 "admin.taghelpers.CustomItemsHelper"
; jstr jls_7f5b707b76b46687 "CustomItemselperFactory"

