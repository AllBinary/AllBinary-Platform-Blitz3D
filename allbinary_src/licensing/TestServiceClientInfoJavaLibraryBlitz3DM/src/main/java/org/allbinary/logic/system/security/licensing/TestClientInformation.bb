; jpackage org.allbinary.logic.system.security.licensing
; jclass TestClientInformation extends AbeClientInformation
Global TestClientInformation__sinit% = 0
Function TestClientInformation__clinit%()
    If (TestClientInformation__sinit <> 0) Then
        Return 0
    EndIf
    TestClientInformation__sinit = 1
    AbeClientInformation__clinit()
    Return 0
    Return 0
End Function
Function TestClientInformation__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestClientInformation__init_0%(this%)
    AbeClientInformation__init_4(this, jr_str(jls_3e40f1e6cbea736d), jr_str(jls_25e64aa754c310d4), jr_str(jls_f45eeb142eff8376), jr_str(jls_890a10788493e3d5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestClientInformation__initFields(this)
    Return 0
    Return 0
End Function
Function TestClientInformation__new_0%()
    Local this%
    TestClientInformation__clinit()
    this = jnew(jcid_TestClientInformation, jsize_TestClientInformation)
    TestClientInformation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_25e64aa754c310d4 "0.0.1"
; jstr jls_3e40f1e6cbea736d "Test App Name"
; jstr jls_890a10788493e3d5 "TA"
; jstr jls_f45eeb142eff8376 "Test App Name 0.0.1"

