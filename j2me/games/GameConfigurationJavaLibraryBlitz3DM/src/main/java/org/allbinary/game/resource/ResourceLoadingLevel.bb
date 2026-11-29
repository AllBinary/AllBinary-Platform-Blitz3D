; jpackage org.allbinary.game.resource
; jclass ResourceLoadingLevel extends Object
; jfield ResourceLoadingLevel name level
Global ResourceLoadingLevel__sinit% = 0
Function ResourceLoadingLevel__clinit%()
    If (ResourceLoadingLevel__sinit <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevel__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ResourceLoadingLevel__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResourceLoadingLevel__init_2%(this%, p_name%, p_level%)
    Local l_name%, l_level%
    l_name = p_name
    l_level = p_level
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResourceLoadingLevel__initFields(this)
    ResourceLoadingLevel__uset_name(this, l_name)
    ResourceLoadingLevel__uset_level(this, l_level)
    Return 0
    Return 0
End Function
Function ResourceLoadingLevel__new_2%(p_name%, p_level%)
    Local this%
    ResourceLoadingLevel__clinit()
    this = jnew(jcid_ResourceLoadingLevel, jsize_ResourceLoadingLevel)
    ResourceLoadingLevel__init_2(this, p_name, p_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResourceLoadingLevel__m_getLevel_0%(this%)
    Return ResourceLoadingLevel__uget_level(this)
    Return 0
    Return 0
End Function
Function ResourceLoadingLevel__m_getName_0%(this%)
    Return ResourceLoadingLevel__uget_name(this)
    Return 0
    Return 0
End Function

