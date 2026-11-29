; jpackage org.allbinary.game.tracking
; jclass TrackingEventFactory extends Object implements AllBinaryEventObjectFactoryInterface
Global TrackingEventFactory__sinit% = 0
Function TrackingEventFactory__clinit%()
    If (TrackingEventFactory__sinit <> 0) Then
        Return 0
    EndIf
    TrackingEventFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TrackingEventFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TrackingEventFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrackingEventFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TrackingEventFactory__new_0%()
    Local this%
    TrackingEventFactory__clinit()
    this = jnew(jcid_TrackingEventFactory, jsize_TrackingEventFactory)
    TrackingEventFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrackingEventFactory__m_getInstance_0%(this%)
    Return TrackingEvent__new_1(TrackingEventHandler__s_getInstance_0())
    Return 0
    Return 0
End Function

