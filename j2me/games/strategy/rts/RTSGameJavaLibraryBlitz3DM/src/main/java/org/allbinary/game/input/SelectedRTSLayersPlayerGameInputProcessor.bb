; jpackage org.allbinary.game.input
; jclass SelectedRTSLayersPlayerGameInputProcessor extends GameInputProcessor
; jfield SelectedRTSLayersPlayerGameInputProcessor selectedRTSLayersPlayerGameInput
Global SelectedRTSLayersPlayerGameInputProcessor__sinit% = 0
Function SelectedRTSLayersPlayerGameInputProcessor__clinit%()
    If (SelectedRTSLayersPlayerGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInputProcessor__sinit = 1
    GameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInputProcessor__init_1%(this%, p_selectedRTSLayersPlayerGameInput%)
    Local l_selectedRTSLayersPlayerGameInput%
    l_selectedRTSLayersPlayerGameInput = p_selectedRTSLayersPlayerGameInput
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInputProcessor__initFields(this)
    SelectedRTSLayersPlayerGameInputProcessor__uset_selectedRTSLayersPlayerGameInput(this, l_selectedRTSLayersPlayerGameInput)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInputProcessor__new_1%(p_selectedRTSLayersPlayerGameInput%)
    Local this%
    SelectedRTSLayersPlayerGameInputProcessor__clinit()
    this = jnew(jcid_SelectedRTSLayersPlayerGameInputProcessor, jsize_SelectedRTSLayersPlayerGameInputProcessor)
    SelectedRTSLayersPlayerGameInputProcessor__init_1(this, p_selectedRTSLayersPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

