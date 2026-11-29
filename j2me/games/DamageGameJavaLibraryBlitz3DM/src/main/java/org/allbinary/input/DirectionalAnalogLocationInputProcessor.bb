; jpackage org.allbinary.input
; jclass DirectionalAnalogLocationInputProcessor extends AnalogLocationInputProcessor implements GameKeyEventSourceInterface
; jfield DirectionalAnalogLocationInputProcessor logUtil inputProcessorArray gameKeyFactory leftGameKeyEvent rightGameKeyEvent upGameKeyEvent downGameKeyEvent leftTriggerGameKeyEvent rightTriggerGameKeyEvent
Global DirectionalAnalogLocationInputProcessor__sinit% = 0
Function DirectionalAnalogLocationInputProcessor__clinit%()
    If (DirectionalAnalogLocationInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__sinit = 1
    AnalogLocationInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function DirectionalAnalogLocationInputProcessor__initFields%(this%)
    DirectionalAnalogLocationInputProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__uset_gameKeyFactory(this, GameKeyFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__uset_leftGameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__uset_rightGameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__uset_upGameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__uset_downGameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__uset_leftTriggerGameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__uset_rightTriggerGameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectionalAnalogLocationInputProcessor__init_1%(this%, p_inputProcessorArray%)
    Local l_inputProcessorArray%, jt_0%, l_e%, l_commonStrings%
    l_inputProcessorArray = p_inputProcessorArray
    AnalogLocationInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionalAnalogLocationInputProcessor__initFields(this)
    DirectionalAnalogLocationInputProcessor__uset_inputProcessorArray(this, l_inputProcessorArray)
    Repeat
        DirectionalAnalogLocationInputProcessor__uset_leftGameKeyEvent(this, jm_getInstanceForInput_2__hOU(GameKeyEventFactory__s_getInstance_0(), this, jgetf_LEFT(DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        DirectionalAnalogLocationInputProcessor__uset_rightGameKeyEvent(this, jm_getInstanceForInput_2__hOU(GameKeyEventFactory__s_getInstance_0(), this, jgetf_RIGHT(DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        DirectionalAnalogLocationInputProcessor__uset_upGameKeyEvent(this, jm_getInstanceForInput_2__hOU(GameKeyEventFactory__s_getInstance_0(), this, jgetf_UP(DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        DirectionalAnalogLocationInputProcessor__uset_downGameKeyEvent(this, jm_getInstanceForInput_2__hOU(GameKeyEventFactory__s_getInstance_0(), this, jgetf_DOWN(DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        DirectionalAnalogLocationInputProcessor__uset_leftTriggerGameKeyEvent(this, jm_getInstanceForInput_2__hOU(GameKeyEventFactory__s_getInstance_0(), this, jgetf_KEY_NUM0(DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        DirectionalAnalogLocationInputProcessor__uset_rightTriggerGameKeyEvent(this, jm_getInstanceForInput_2__hOU(GameKeyEventFactory__s_getInstance_0(), this, jgetf_KEY_NUM5(DirectionalAnalogLocationInputProcessor__uget_gameKeyFactory(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(DirectionalAnalogLocationInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectionalAnalogLocationInputProcessor__new_1%(p_inputProcessorArray%)
    Local this%
    DirectionalAnalogLocationInputProcessor__clinit()
    this = jnew(jcid_DirectionalAnalogLocationInputProcessor, jsize_DirectionalAnalogLocationInputProcessor)
    DirectionalAnalogLocationInputProcessor__init_1(this, p_inputProcessorArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectionalAnalogLocationInputProcessor__m_process_2__pOO%(this%, p_allbinaryLayerManager%, p_analogLocationInput%)
    Local l_allbinaryLayerManager%, l_analogLocationInput%, l_customGPoint%, l_x%, l_y%, l_leftTrigger%
    Local l_rightTrigger%, jt_0%, l_e%, l_commonStrings%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_analogLocationInput = p_analogLocationInput
    Repeat
        l_customGPoint = 0
        l_customGPoint = jm_getCustomGPoint_0(l_analogLocationInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_x = jm_getX_0(l_customGPoint)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = jm_getY_0(l_customGPoint)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_leftTrigger = jm_getLeftTrigger_0(l_analogLocationInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rightTrigger = jm_getRightTrigger_0(l_analogLocationInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_x < 0) Then
            jm_processAnalog_3__hOOI(jr_aget(DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray(this), jm_getKey_0(DirectionalAnalogLocationInputProcessor__uget_leftGameKeyEvent(this))), l_allbinaryLayerManager, DirectionalAnalogLocationInputProcessor__uget_leftGameKeyEvent(this), l_x)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_x > 0) Then
            jm_processAnalog_3__hOOI(jr_aget(DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray(this), jm_getKey_0(DirectionalAnalogLocationInputProcessor__uget_rightGameKeyEvent(this))), l_allbinaryLayerManager, DirectionalAnalogLocationInputProcessor__uget_rightGameKeyEvent(this), l_x)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_y < 0) Then
            jm_processAnalog_3__hOOI(jr_aget(DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray(this), jm_getKey_0(DirectionalAnalogLocationInputProcessor__uget_downGameKeyEvent(this))), l_allbinaryLayerManager, DirectionalAnalogLocationInputProcessor__uget_downGameKeyEvent(this), l_y)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_y > 0) Then
            jm_processAnalog_3__hOOI(jr_aget(DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray(this), jm_getKey_0(DirectionalAnalogLocationInputProcessor__uget_upGameKeyEvent(this))), l_allbinaryLayerManager, DirectionalAnalogLocationInputProcessor__uget_upGameKeyEvent(this), l_y)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_leftTrigger > 0) Then
            jm_processAnalog_3__hOOI(jr_aget(DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray(this), jm_getKey_0(DirectionalAnalogLocationInputProcessor__uget_leftTriggerGameKeyEvent(this))), l_allbinaryLayerManager, DirectionalAnalogLocationInputProcessor__uget_leftTriggerGameKeyEvent(this), l_leftTrigger)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_rightTrigger > 0) Then
            jm_processAnalog_3__hOOI(jr_aget(DirectionalAnalogLocationInputProcessor__uget_inputProcessorArray(this), jm_getKey_0(DirectionalAnalogLocationInputProcessor__uget_rightTriggerGameKeyEvent(this))), l_allbinaryLayerManager, DirectionalAnalogLocationInputProcessor__uget_rightTriggerGameKeyEvent(this), l_rightTrigger)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(DirectionalAnalogLocationInputProcessor__uget_logUtil(this), jr_str(jls_4243c14405eeda14), this, jgetf_PROCESS(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectionalAnalogLocationInputProcessor__m_getSourceId_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_4243c14405eeda14 "Unable to process analog input"

