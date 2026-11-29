; jpackage org.allbinary.game.ag.layer.hud.basic
; jclass NextUnremoveableProcessor extends Processor
; jfield NextUnremoveableProcessor updateMeasurementProcessor
Global NextUnremoveableProcessor__sinit% = 0
Function NextUnremoveableProcessor__clinit%()
    If (NextUnremoveableProcessor__sinit <> 0) Then
        Return 0
    EndIf
    NextUnremoveableProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function NextUnremoveableProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NextUnremoveableProcessor__init_1%(this%, p_updateMeasurementProcessor%)
    Local l_updateMeasurementProcessor%
    l_updateMeasurementProcessor = p_updateMeasurementProcessor
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NextUnremoveableProcessor__initFields(this)
    NextUnremoveableProcessor__uset_updateMeasurementProcessor(this, l_updateMeasurementProcessor)
    Return 0
    Return 0
End Function
Function NextUnremoveableProcessor__new_1%(p_updateMeasurementProcessor%)
    Local this%
    NextUnremoveableProcessor__clinit()
    this = jnew(jcid_NextUnremoveableProcessor, jsize_NextUnremoveableProcessor)
    NextUnremoveableProcessor__init_1(this, p_updateMeasurementProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NextUnremoveableProcessor__m_process_0%(this%)
    jm_setNextUnremoveableProcess_0(NextUnremoveableProcessor__uget_updateMeasurementProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

