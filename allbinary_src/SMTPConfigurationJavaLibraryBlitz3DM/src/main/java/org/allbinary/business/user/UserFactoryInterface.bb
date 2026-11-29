; jpackage org.allbinary.business.user
; jinterface UserFactoryInterface extends Serializable
; jabstract UserFactoryInterface getInstance_1
Global UserFactoryInterface__sinit% = 0
Function UserFactoryInterface__clinit%()
    If (UserFactoryInterface__sinit <> 0) Then
        Return 0
    EndIf
    UserFactoryInterface__sinit = 1
    Return 0
    Return 0
End Function

