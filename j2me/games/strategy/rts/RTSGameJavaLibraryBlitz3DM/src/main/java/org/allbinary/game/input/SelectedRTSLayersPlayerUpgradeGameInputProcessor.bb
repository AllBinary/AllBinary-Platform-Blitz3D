; jpackage org.allbinary.game.input
; jclass SelectedRTSLayersPlayerUpgradeGameInputProcessor extends SelectedRTSLayersPlayerGameInputProcessor
Global SelectedRTSLayersPlayerUpgradeGameInputProcessor__sinit% = 0
Function SelectedRTSLayersPlayerUpgradeGameInputProcessor__clinit%()
    If (SelectedRTSLayersPlayerUpgradeGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerUpgradeGameInputProcessor__sinit = 1
    SelectedRTSLayersPlayerGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerUpgradeGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerUpgradeGameInputProcessor__init_1%(this%, p_selectedRTSLayersPlayerGameInput%)
    Local l_selectedRTSLayersPlayerGameInput%
    l_selectedRTSLayersPlayerGameInput = p_selectedRTSLayersPlayerGameInput
    SelectedRTSLayersPlayerGameInputProcessor__init_1(this, l_selectedRTSLayersPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerUpgradeGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerUpgradeGameInputProcessor__new_1%(p_selectedRTSLayersPlayerGameInput%)
    Local this%
    SelectedRTSLayersPlayerUpgradeGameInputProcessor__clinit()
    this = jnew(jcid_SelectedRTSLayersPlayerUpgradeGameInputProcessor, jsize_SelectedRTSLayersPlayerUpgradeGameInputProcessor)
    SelectedRTSLayersPlayerUpgradeGameInputProcessor__init_1(this, p_selectedRTSLayersPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectedRTSLayersPlayerUpgradeGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_upgrade_0(SelectedRTSLayersPlayerUpgradeGameInputProcessor__uget_selectedRTSLayersPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

