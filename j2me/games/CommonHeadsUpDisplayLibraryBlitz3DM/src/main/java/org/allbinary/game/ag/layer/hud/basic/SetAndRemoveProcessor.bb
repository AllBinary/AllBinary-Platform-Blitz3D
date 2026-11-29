; jpackage org.allbinary.game.ag.layer.hud.basic
; jclass SetAndRemoveProcessor extends Processor
; jfield SetAndRemoveProcessor updateMeasurementProcessor
Global SetAndRemoveProcessor__sinit% = 0
Function SetAndRemoveProcessor__clinit%()
    If (SetAndRemoveProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SetAndRemoveProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function SetAndRemoveProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SetAndRemoveProcessor__init_1%(this%, p_updateMeasurementProcessor%)
    Local l_updateMeasurementProcessor%
    l_updateMeasurementProcessor = p_updateMeasurementProcessor
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SetAndRemoveProcessor__initFields(this)
    SetAndRemoveProcessor__uset_updateMeasurementProcessor(this, l_updateMeasurementProcessor)
    Return 0
    Return 0
End Function
Function SetAndRemoveProcessor__new_1%(p_updateMeasurementProcessor%)
    Local this%
    SetAndRemoveProcessor__clinit()
    this = jnew(jcid_SetAndRemoveProcessor, jsize_SetAndRemoveProcessor)
    SetAndRemoveProcessor__init_1(this, p_updateMeasurementProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SetAndRemoveProcessor__m_process_0%(this%)
    jm_setAndRemoveProcess_0(SetAndRemoveProcessor__uget_updateMeasurementProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

