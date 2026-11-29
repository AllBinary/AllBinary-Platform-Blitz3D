; jpackage org.allbinary.media.graphics.geography.map.drop
; jclass NullDropCellPositionGenerator extends BaseDropCellPositionGenerator
Global NullDropCellPositionGenerator__sinit% = 0
Global NullDropCellPositionGenerator__sv_instance% = 0
Function NullDropCellPositionGenerator__sget_instance%()
    NullDropCellPositionGenerator__clinit()
    Return NullDropCellPositionGenerator__sv_instance
    Return 0
End Function
Function NullDropCellPositionGenerator__sset_instance%(v%)
    NullDropCellPositionGenerator__clinit()
    NullDropCellPositionGenerator__sv_instance = v
    Return v
    Return 0
End Function
Function NullDropCellPositionGenerator__clinit%()
    If (NullDropCellPositionGenerator__sinit <> 0) Then
        Return 0
    EndIf
    NullDropCellPositionGenerator__sinit = 1
    BaseDropCellPositionGenerator__clinit()
    NullDropCellPositionGenerator__sv_instance = NullDropCellPositionGenerator__new_0()
    Return 0
    Return 0
End Function
Function NullDropCellPositionGenerator__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullDropCellPositionGenerator__init_0%(this%)
    BaseDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullDropCellPositionGenerator__initFields(this)
    Return 0
End Function
Function NullDropCellPositionGenerator__new_0%()
    Local this%
    NullDropCellPositionGenerator__clinit()
    this = jnew(jcid_NullDropCellPositionGenerator, jsize_NullDropCellPositionGenerator)
    NullDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullDropCellPositionGenerator__s_getInstance_0%()
    NullDropCellPositionGenerator__clinit()
    Return NullDropCellPositionGenerator__sget_instance()
    Return 0
    Return 0
End Function

