; jpackage org.allbinary.game.gd.resource
; jclass GDLazyResources extends Object
; jfield GDLazyResources imageResourceWidthArray imageResourceHeightArray requiredResourcesBeforeLoadingArray
Global GDLazyResources__sinit% = 0
Global GDLazyResources__sv_instance% = 0
Function GDLazyResources__sget_instance%()
    GDLazyResources__clinit()
    Return GDLazyResources__sv_instance
    Return 0
End Function
Function GDLazyResources__sset_instance%(v%)
    GDLazyResources__clinit()
    GDLazyResources__sv_instance = v
    Return v
    Return 0
End Function
Function GDLazyResources__clinit%()
    If (GDLazyResources__sinit <> 0) Then
        Return 0
    EndIf
    GDLazyResources__sinit = 1
    Object__clinit()
    GDLazyResources__sv_instance = GDLazyResources__new_0()
    Return 0
    Return 0
End Function
Function GDLazyResources__initFields%(this%)
    GDLazyResources__uset_imageResourceWidthArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GDLazyResources__uset_imageResourceHeightArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GDLazyResources__uset_requiredResourcesBeforeLoadingArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GDLazyResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GDLazyResources__initFields(this)
    Return 0
End Function
Function GDLazyResources__new_0%()
    Local this%
    GDLazyResources__clinit()
    this = jnew(jcid_GDLazyResources, jsize_GDLazyResources)
    GDLazyResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GDLazyResources__s_getInstance_0%()
    GDLazyResources__clinit()
    Return GDLazyResources__sget_instance()
    Return 0
    Return 0
End Function

