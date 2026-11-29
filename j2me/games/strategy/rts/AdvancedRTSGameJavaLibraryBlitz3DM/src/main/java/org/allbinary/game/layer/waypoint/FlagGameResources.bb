; jpackage org.allbinary.game.layer.waypoint
; jclass FlagGameResources extends BasicGameResources
; jfield FlagGameResources NAME RESOURCE_ICON_ANIMATION RESOURCE_ICON_BUILD RESOURCE_ICON ICON_SIZE
Global FlagGameResources__sinit% = 0
Global FlagGameResources__sv_ICON% = 0
Function FlagGameResources__sget_ICON%()
    FlagGameResources__clinit()
    Return FlagGameResources__sv_ICON
    Return 0
End Function
Function FlagGameResources__sset_ICON%(v%)
    FlagGameResources__clinit()
    FlagGameResources__sv_ICON = v
    Return v
    Return 0
End Function
Global FlagGameResources__sv_BUILD% = 0
Function FlagGameResources__sget_BUILD%()
    FlagGameResources__clinit()
    Return FlagGameResources__sv_BUILD
    Return 0
End Function
Function FlagGameResources__sset_BUILD%(v%)
    FlagGameResources__clinit()
    FlagGameResources__sv_BUILD = v
    Return v
    Return 0
End Function
Global FlagGameResources__sv_DESTROY% = 0
Function FlagGameResources__sget_DESTROY%()
    FlagGameResources__clinit()
    Return FlagGameResources__sv_DESTROY
    Return 0
End Function
Function FlagGameResources__sset_DESTROY%(v%)
    FlagGameResources__clinit()
    FlagGameResources__sv_DESTROY = v
    Return v
    Return 0
End Function
Global FlagGameResources__sv_ICON_BUILD% = 0
Function FlagGameResources__sget_ICON_BUILD%()
    FlagGameResources__clinit()
    Return FlagGameResources__sv_ICON_BUILD
    Return 0
End Function
Function FlagGameResources__sset_ICON_BUILD%(v%)
    FlagGameResources__clinit()
    FlagGameResources__sv_ICON_BUILD = v
    Return v
    Return 0
End Function
Function FlagGameResources__clinit%()
    If (FlagGameResources__sinit <> 0) Then
        Return 0
    EndIf
    FlagGameResources__sinit = 1
    BasicGameResources__clinit()
    FlagGameResources__sv_ICON = jr_str(jls_3c0b436666e58fde)
    FlagGameResources__sv_BUILD = jr_str(jls_0c26655a7ce8e675)
    FlagGameResources__sv_DESTROY = jr_str(jls_a13602fe448ade02)
    FlagGameResources__sv_ICON_BUILD = jr_concat(jr_str(jls_3c0b436666e58fde), FlagGameResources__sget_BUILD())
    Return 0
    Return 0
End Function
Function FlagGameResources__initFields%(this%)
    FlagGameResources__uset_NAME(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_RESOURCE_ICON_ANIMATION(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_RESOURCE_ICON_BUILD(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_RESOURCE_ICON(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_ICON_SIZE(this, jr_str(jls_640c1947f2291731))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FlagGameResources__init_0%(this%)
    BasicGameResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__initFields(this)
    Return 0
    Return 0
End Function
Function FlagGameResources__new_0%()
    Local this%
    FlagGameResources__clinit()
    this = jnew(jcid_FlagGameResources, jsize_FlagGameResources)
    FlagGameResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FlagGameResources__m_append_2__pSS%(this%, p_ROOT%, p_sizeString%)
    Local l_ROOT%, l_sizeString%, l_string%
    l_ROOT = p_ROOT
    l_sizeString = p_sizeString
    BasicGameResources__m_append_2__hSS(this, l_ROOT, l_sizeString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_string = jm_getName_0(GameGraphicsResourceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(BasicGameResources__sget_stringBuffer(), 0, jm_length_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_ROOT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), FlagGameResources__sget_DESTROY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_sizeString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_RESOURCE_DESTROY(this, jm_toString_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(BasicGameResources__sget_stringBuffer(), 0, jm_length_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), FlagGameResources__sget_ICON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_ROOT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_RESOURCE_ICON_ANIMATION(this, jm_toString_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(BasicGameResources__sget_stringBuffer(), 0, jm_length_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_ROOT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), FlagGameResources__sget_ICON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), FlagGameResources__uget_ICON_SIZE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_RESOURCE_ICON(this, jm_toString_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(BasicGameResources__sget_stringBuffer(), 0, jm_length_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_ROOT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), FlagGameResources__sget_ICON_BUILD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), FlagGameResources__uget_ICON_SIZE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlagGameResources__uset_RESOURCE_ICON_BUILD(this, jm_toString_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0c26655a7ce8e675 "_build"
; jstr jls_3c0b436666e58fde "_icon"
; jstr jls_640c1947f2291731 "_64_by_64.png"
; jstr jls_a13602fe448ade02 "_destroy"

