; jpackage org.allbinary.media.graphics.geography.map
; jclass PathData extends Object
; jfield PathData OFFSET
Global PathData__sinit% = 0
Global PathData__sv_instance% = 0
Function PathData__sget_instance%()
    PathData__clinit()
    Return PathData__sv_instance
    Return 0
End Function
Function PathData__sset_instance%(v%)
    PathData__clinit()
    PathData__sv_instance = v
    Return v
    Return 0
End Function
Function PathData__clinit%()
    If (PathData__sinit <> 0) Then
        Return 0
    EndIf
    PathData__sinit = 1
    Object__clinit()
    PathData__sv_instance = PathData__new_0()
    Return 0
    Return 0
End Function
Function PathData__initFields%(this%)
    PathData__uset_OFFSET(this, 400)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PathData__initFields(this)
    Return 0
End Function
Function PathData__new_0%()
    Local this%
    PathData__clinit()
    this = jnew(jcid_PathData, jsize_PathData)
    PathData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathData__s_getInstance_0%()
    PathData__clinit()
    Return PathData__sget_instance()
    Return 0
    Return 0
End Function

