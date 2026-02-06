package jp.co.ntt_f.ops.message.cs.support.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 対応の電文の抽象クラスです。</p>
 * <p>[詳 細] デシションポイントでプロセッサ分岐を判定する値、
 *           「デシションタイプ」を保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public abstract class AbstractSupportRequestMsgBO extends AbstractCsMessage {

    /**
     * P1(プロセッサ1)の処理へ分岐します。
     * 検索ボタン押下制御処理
     */
    public static final int DESISION_TYPE_P_1 = 0;

    /**
     * P2(プロセッサ2)の処理へ分岐します。
     * 入力履歴ボタン押下制御処理
     */
    public static final int DESISION_TYPE_P_2 = 1;

    /**
     * P3(プロセッサ3)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_3 = 2;

    /**
     * P4(プロセッサ4)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_4 = 3;

    /**
     * P5(プロセッサ5)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_5 = 4;

    /**
     * P6(プロセッサ6)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_6 = 5;

    /**
     * P7(プロセッサ7)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_7 = 6;

    /**
     * P8(プロセッサ8)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_8 = 7;

    /**
     * P9(プロセッサ9)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_9 = 8;

    /**
     * P10(プロセッサ10)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_10 = 9;

    /**
     * P11(プロセッサ11)の処理へ分岐します。
     * ドロップダウンリスト選択変更制御処理
     */
    public static final int DESISION_TYPE_P_11 = 10;

    /**
     * メッセージ種別が「エラー」であることを示します。
     */
    public static final int MESSAGE_KIND_ERROR = 0;

    /**
     * メッセージ種別が「案内」であることを示します。
     */
    public static final int MESSAGE_KIND_INFORMATION = 1;

    /**
     * メッセージ種別が「警告」であることを示します。
     */
    public static final int MESSAGE_KIND_WARNING = 2;

    /**
     * メッセージ種別が「確認」であることを示します。
     */
    public static final int MESSAGE_KIND_QUESTION = 3;

    /**
     * メッセージ種別が「処理中」であることを示します。
     */
    public static final int MESSAGE_KIND_PROCESS = 4;

    /**
     * メッセージ種別が「メッセージ無し」であることを示します。
     */
    public static final int MESSAGE_KIND_NOTHING = 5;

    /**
     * ボタン種別が「OK ボタン」であることを示します。
     */
    public static final int BUTTON_KIND_OK = 0;

    /**
     * ボタン種別が「YES/NO ボタン」であることを示します。
     */
    public static final int BUTTON_KIND_YESNO = 1;

    /**
     * ボタン種別が「ボタン無し」であることを示します。
     */
    public static final int BUTTON_KIND_NOTHING = 2;

    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: AbstractSupportRequestMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * DP1(デシジョンポイント１)の分岐タイプです。
     */
    private int desisionType;

    /**
     * メッセージ種別です。
     */
    private int messageKind = MESSAGE_KIND_ERROR;

    /**
     * ボタン種別です。
     */
    private int buttonKind = BUTTON_KIND_OK;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public AbstractSupportRequestMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        // メッセージ種別のデフォルトを設定します。
        setMessageKind(MESSAGE_KIND_ERROR);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractSupportRequestMsgBO() {
        super();
        // メッセージ種別のデフォルトを設定します。
        setMessageKind(MESSAGE_KIND_ERROR);
    }

    /**
     * <p>[概 要] DP1(デシジョンポイント１)の分岐タイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DP1の分岐タイプ
     */
    public int getDesisionType() {
        return desisionType;
    }

    /**
     * <p>[概 要] DP1(デシジョンポイント１)の分岐タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType DP1の分岐タイプ
     */
    public void setDesisionType(int newDesisionType) {
        this.desisionType = newDesisionType;
    }

    /**
     * <p>[概 要] メッセージ種別を返します。</p>
     * <p>[詳 細] 業務側で設定されなかった場合、「エラー」になります。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージ種別
     */
    public int getMessageKind() {
        return messageKind;
    }

    /**
     * <p>[概 要] メッセージ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMessageKind メッセージ種別
     */
    public void setMessageKind(int newMessageKind) {
        messageKind = newMessageKind;
    }
    

    /**
     * <p>[概 要] ボタン種別を返します。</p>
     * <p>[詳 細] 業務側で設定されなかった場合、「OK」ボタンになります。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボタン種別
     */
    public int getButtonKind() {
        return buttonKind;
    }

    /**
     * <p>[概 要] ボタン種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newButtonKind ボタン種別
     */
    public void setButtonKind(int newButtonKind) {
        buttonKind = newButtonKind;
    }
}

/*
 * $Log: AbstractSupportRequestMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
