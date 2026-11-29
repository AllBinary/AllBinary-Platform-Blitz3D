; jpackage org.allbinary.game.input
; jclass LocalPlayerInputIdFactory extends Object
; jfield LocalPlayerInputIdFactory logUtil MAX_NUMBER_OF_PLAYERS MAX_FAST_DEVICEID deviceIdToplayerId playerIdToDeviceId playersInPlay totalDevicesMapped
Global LocalPlayerInputIdFactory__sinit% = 0
Global LocalPlayerInputIdFactory__sv_instance% = 0
Function LocalPlayerInputIdFactory__sget_instance%()
    LocalPlayerInputIdFactory__clinit()
    Return LocalPlayerInputIdFactory__sv_instance
    Return 0
End Function
Function LocalPlayerInputIdFactory__sset_instance%(v%)
    LocalPlayerInputIdFactory__clinit()
    LocalPlayerInputIdFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LocalPlayerInputIdFactory__clinit%()
    If (LocalPlayerInputIdFactory__sinit <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__sinit = 1
    Object__clinit()
    LocalPlayerInputIdFactory__sv_instance = LocalPlayerInputIdFactory__new_0()
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__initFields%(this%)
    LocalPlayerInputIdFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__uset_MAX_NUMBER_OF_PLAYERS(this, 6)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__uset_MAX_FAST_DEVICEID(this, 65)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__uset_deviceIdToplayerId(this, jr_newArray(LocalPlayerInputIdFactory__uget_MAX_FAST_DEVICEID(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__uset_playerIdToDeviceId(this, jr_newArray(LocalPlayerInputIdFactory__uget_MAX_NUMBER_OF_PLAYERS(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__uset_playersInPlay(this, jr_newArray(LocalPlayerInputIdFactory__uget_MAX_NUMBER_OF_PLAYERS(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__uset_totalDevicesMapped(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__init_0%(this%)
    Local l_index%, jfirst_N67697%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__initFields(this)
    l_index = (jr_alen(LocalPlayerInputIdFactory__uget_deviceIdToplayerId(this)) - 1)
    jfirst_N67697 = 1
    Repeat
        If (Not jfirst_N67697) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67697 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(LocalPlayerInputIdFactory__uget_deviceIdToplayerId(this), l_index, ($FFFFFFFF))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__new_0%()
    Local this%
    LocalPlayerInputIdFactory__clinit()
    this = jnew(jcid_LocalPlayerInputIdFactory, jsize_LocalPlayerInputIdFactory)
    LocalPlayerInputIdFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LocalPlayerInputIdFactory__s_getInstance_0%()
    LocalPlayerInputIdFactory__clinit()
    Return LocalPlayerInputIdFactory__sget_instance()
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__m_getDeviceId_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    Return jr_aget(LocalPlayerInputIdFactory__uget_playerIdToDeviceId(this), l_playerInputId)
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__m_getPlayerForDevice_1__pI%(this%, p_deviceId%)
    Local l_deviceId%, l_index%, l_playerInputId%, jfirst_N68032%
    l_deviceId = p_deviceId
    l_index = 0
    If (l_deviceId < LocalPlayerInputIdFactory__uget_MAX_FAST_DEVICEID(this)) Then
        l_playerInputId = jr_aget(LocalPlayerInputIdFactory__uget_deviceIdToplayerId(this), l_deviceId)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_playerInputId <> ($FFFFFFFF)) Then
            Return l_playerInputId
        EndIf
    Else
        l_index = (LocalPlayerInputIdFactory__uget_totalDevicesMapped(this) - 1)
        jfirst_N68032 = 1
        Repeat
            If (Not jfirst_N68032) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N68032 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            If (jr_aget(LocalPlayerInputIdFactory__uget_playerIdToDeviceId(this), l_index) = l_deviceId) Then
                Return l_index
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_index = LocalPlayerInputIdFactory__uget_totalDevicesMapped(this)
    If (l_deviceId < LocalPlayerInputIdFactory__uget_MAX_FAST_DEVICEID(this)) Then
        jr_aset(LocalPlayerInputIdFactory__uget_deviceIdToplayerId(this), l_deviceId, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(LocalPlayerInputIdFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_04b5b5d8c09f4157)), l_deviceId), jr_str(jls_9a71245d486beb07))), this, jr_str(jls_40ad52d5d4e292f5))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jr_aset(LocalPlayerInputIdFactory__uget_playerIdToDeviceId(this), l_index, l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPlayer_1__hI(AnalogLocationInputFactory__s_getInstance_0(), LocalPlayerInputIdFactory__uget_totalDevicesMapped(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LocalPlayerInputIdFactory__uset_totalDevicesMapped(this, (LocalPlayerInputIdFactory__uget_totalDevicesMapped(this) + 1))
    jm_putF_3__hSOS(LocalPlayerInputIdFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_04b5b5d8c09f4157)), l_deviceId), jr_str(jls_0098181021c1f0f8)), l_index), jr_str(jls_8ca335ed0a0b0851)), LocalPlayerInputIdFactory__uget_totalDevicesMapped(this))), this, jr_str(jls_40ad52d5d4e292f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_index
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__m_getTotalDevicesInPlay_0%(this%)
    Local l_total%, l_index%, jfirst_N68841%
    l_total = 0
    l_index = (LocalPlayerInputIdFactory__uget_totalDevicesMapped(this) - 1)
    jfirst_N68841 = 1
    Repeat
        If (Not jfirst_N68841) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68841 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (jr_aget(LocalPlayerInputIdFactory__uget_playersInPlay(this), l_index) = 1) Then
            l_total = (l_total + 1)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_total
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__m_isPlayerInPlay_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    Return jr_aget(LocalPlayerInputIdFactory__uget_playersInPlay(this), l_playerInputId)
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__m_setPlayerInPlay_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    jm_putF_3__hSOS(LocalPlayerInputIdFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_a407d3c9f63697ad)), l_playerInputId)), this, jr_str(jls_6bf644e11250fc06))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(LocalPlayerInputIdFactory__uget_playersInPlay(this), l_playerInputId, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__m_setPlayerOutOfPlay_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    jm_putF_3__hSOS(LocalPlayerInputIdFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_1ff3668e792dfe64)), l_playerInputId)), this, jr_str(jls_6fd80ea964ca0ad4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(LocalPlayerInputIdFactory__uget_playersInPlay(this), l_playerInputId, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LocalPlayerInputIdFactory__m_getPlayersInPlay_0%(this%)
    Return LocalPlayerInputIdFactory__uget_playersInPlay(this)
    Return 0
    Return 0
End Function
; jstr jls_0098181021c1f0f8 " at: "
; jstr jls_04b5b5d8c09f4157 "Added DeviceId: "
; jstr jls_1ff3668e792dfe64 "Setting PlayerOutOfPlay with playerInputId: "
; jstr jls_40ad52d5d4e292f5 "getPlayerForDevice"
; jstr jls_6bf644e11250fc06 "setPlayerInPlay"
; jstr jls_6fd80ea964ca0ad4 "setPlayerOutOfPlay"
; jstr jls_8ca335ed0a0b0851 " Total: "
; jstr jls_9a71245d486beb07 " beyond fast Id list"
; jstr jls_a407d3c9f63697ad "Setting PlayerInPlay with playerInputId: "

