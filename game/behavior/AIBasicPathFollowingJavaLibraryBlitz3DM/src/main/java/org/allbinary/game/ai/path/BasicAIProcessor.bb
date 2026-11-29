; jpackage org.allbinary.game.ai.path
; jclass BasicAIProcessor extends Object
; jfield BasicAIProcessor name geographicMapCellHistory geographicMapCellPositionBasicArrayList geographicMapCellPathHistoryInfo basicAI geographicMapDirectionUtil
Global BasicAIProcessor__sinit% = 0
Function BasicAIProcessor__clinit%()
    If (BasicAIProcessor__sinit <> 0) Then
        Return 0
    EndIf
    BasicAIProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicAIProcessor__initFields%(this%)
    BasicAIProcessor__uset_geographicMapDirectionUtil(this, GeographicMapDirectionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAIProcessor__init_6%(this%, p_name%, p_geographicMapCellHistory%, p_geographicMapCellPathHistoryInfo%, p_chosenPathList%, p_angleInfo%, p_seed%)
    Local l_name%, l_geographicMapCellHistory%, l_geographicMapCellPathHistoryInfo%, l_chosenPathList%
    Local l_angleInfo%, l_seed%
    l_name = p_name
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_geographicMapCellPathHistoryInfo = p_geographicMapCellPathHistoryInfo
    l_chosenPathList = p_chosenPathList
    l_angleInfo = p_angleInfo
    l_seed = p_seed
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAIProcessor__initFields(this)
    BasicAIProcessor__uset_name(this, l_name)
    BasicAIProcessor__uset_geographicMapCellHistory(this, l_geographicMapCellHistory)
    BasicAIProcessor__uset_geographicMapCellPositionBasicArrayList(this, l_chosenPathList)
    BasicAIProcessor__uset_geographicMapCellPathHistoryInfo(this, l_geographicMapCellPathHistoryInfo)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setNewPath_2__hOO(this, l_geographicMapCellHistory, l_chosenPathList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAIProcessor__uset_basicAI(this, BasicDirectionAIHelper__new_2(jm_getName_0(this), l_angleInfo))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAIProcessor__new_6%(p_name%, p_geographicMapCellHistory%, p_geographicMapCellPathHistoryInfo%, p_chosenPathList%, p_angleInfo%, p_seed%)
    Local this%
    BasicAIProcessor__clinit()
    this = jnew(jcid_BasicAIProcessor, jsize_BasicAIProcessor)
    BasicAIProcessor__init_6(this, p_name, p_geographicMapCellHistory, p_geographicMapCellPathHistoryInfo, p_chosenPathList, p_angleInfo, p_seed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicAIProcessor__m_setNewPath_2__pOO%(this%, p_geographicMapCellHistory%, p_chosenPathList%)
    Local l_geographicMapCellHistory%, l_chosenPathList%
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_chosenPathList = p_chosenPathList
    jm_setGeographicMapCellHistory_1__hO(this, l_geographicMapCellHistory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAIProcessor__uset_geographicMapCellPositionBasicArrayList(this, l_chosenPathList)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_init_0%(this%)
    BasicAIProcessor__uset_geographicMapCellPathHistoryInfo(this, GeographicMapCellPathHistoryInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreviousOnPathGeographicMapCellPosition_1__hO(BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this), jm_get_1__hI(BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList(this), (jm_size_0(BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList(this)) - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setNextOnPathGeographicMapCellPosition_1__hO(BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this), jm_get_1__hI(BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList(this), (jm_size_0(BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList(this)) - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_goTowardNextChosenOnPathPosition_1__pO%(this%, p_currentGeographicMapCellPosition%)
    Local l_currentGeographicMapCellPosition%, l_keyDirection%, l_goToGeographicMapCellPosition%
    Local l_geographicMapDirectionData%
    l_currentGeographicMapCellPosition = p_currentGeographicMapCellPosition
    l_keyDirection = ($FFFFFFFF)
    l_goToGeographicMapCellPosition = jm_getNextChosenOnPathGeographicMapCellPosition_0(BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapDirectionData = jm_getDirectionFromCellPositionToAdjacentCellPosition_2__hOO(BasicAIProcessor__uget_geographicMapDirectionUtil(this), l_currentGeographicMapCellPosition, l_goToGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapDirectionData = jgetf_NOT_BORDERED_WITH(DirectionFactory__s_getInstance_0())) Then
        l_geographicMapDirectionData = jm_getDirectionFromCellPositionToCellPosition_2__hOO(BasicAIProcessor__uget_geographicMapDirectionUtil(this), l_currentGeographicMapCellPosition, l_goToGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_keyDirection = jm_getAIKeyPressedFromDirection_1__hO(BasicAIProcessor__uget_basicAI(this), l_geographicMapDirectionData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_keyDirection
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_update_0%(this%)
    jm_setNextUnvisitedOnPathGeographicMapCellPosition_1__hU(BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this), jm_getFirstUnvisited_0(jm_getGeographicMapCellHistory_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setNextChosenOnPathGeographicMapCellPosition_1__hU(BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this), jm_getNextUnvisitedOnPathGeographicMapCellPosition_0(BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_processAI_2__pOO%(this%, p_myManager%, p_currentGeographicMapCellPosition%)
    Local l_myManager%, l_currentGeographicMapCellPosition%, l_keyDirection%
    l_myManager = p_myManager
    l_currentGeographicMapCellPosition = p_currentGeographicMapCellPosition
    l_keyDirection = ($FFFFFFFF)
    If (jm_contains_1__hO(BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList(this), l_currentGeographicMapCellPosition) <> 0) Then
        jm_update_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_keyDirection = jm_goTowardNextChosenOnPathPosition_1__hO(this, l_currentGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setPreviousOnPathGeographicMapCellPosition_1__hO(BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this), l_currentGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_keyDirection = jm_goTowardNextChosenOnPathPosition_1__hO(this, l_currentGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_keyDirection
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_getName_0%(this%)
    Return BasicAIProcessor__uget_name(this)
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    BasicAIProcessor__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_getGeographicMapCellPathHistoryInfo_0%(this%)
    Return BasicAIProcessor__uget_geographicMapCellPathHistoryInfo(this)
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_setGeographicMapCellPathHistoryInfo_1__pO%(this%, p_geographicMapCellPathHistoryInfo%)
    Local l_geographicMapCellPathHistoryInfo%
    l_geographicMapCellPathHistoryInfo = p_geographicMapCellPathHistoryInfo
    BasicAIProcessor__uset_geographicMapCellPathHistoryInfo(this, l_geographicMapCellPathHistoryInfo)
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_getGeographicMapCellHistory_0%(this%)
    Return BasicAIProcessor__uget_geographicMapCellHistory(this)
    Return 0
    Return 0
End Function
Function BasicAIProcessor__m_setGeographicMapCellHistory_1__pO%(this%, p_geographicMapCellHistory%)
    Local l_geographicMapCellHistory%
    l_geographicMapCellHistory = p_geographicMapCellHistory
    BasicAIProcessor__uset_geographicMapCellHistory(this, l_geographicMapCellHistory)
    Return 0
    Return 0
End Function

