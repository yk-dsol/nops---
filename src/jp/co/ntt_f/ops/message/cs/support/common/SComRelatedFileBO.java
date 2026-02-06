package jp.co.ntt_f.ops.message.cs.support.common;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 関連ファイル機能ビジネスオブジェクトクラスです。</p>
 * <p>[詳 細] 関連ファイル共通機能を呼び出す場合、パラメータと結果の受け渡しに使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/5/30 CWK2-0163 SI4対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/5/30 和泉 龍 CWK2-0163 SI4 関連ファイル上限値対応
 */
public class SComRelatedFileBO
        extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComRelatedFileBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能モード（一覧）です。
     */
    public static final int OPSBT_LIST = 1;

    /**
     * 機能モード（ダウンロード）です。
     */
    public static final int OPSBT_DOWNLOAD = 2;

    /**
     * 機能モード（追加）です。
     */
    public static final int OPSBT_ADD = 3;

    /**
     * 機能モード（削除）です。
     */
    public static final int OPSBT_DEL = 4;

    /**
     * 機能モード（追加＋削除）です。
     */
    public static final int OPSBT_ADD_AND_DEL = 5;

    /**
     * APエラー(パラメータチェックエラー) です。
     */
    public static final String ERROR_INVALID_PARAM = "CE01";

    /**
     * APエラー(激甚中更新不可) です。
     */
    public static final String ERROR_SVRE = "CE02";

    /**
     * APエラー(権限無し) です。
     */
    public static final String ERROR_AUTH_NONE = "CE03";

    /**
     * APエラー(取得対象データが存在しません) です。
     */
    public static final String ERROR_NOT_EXIST = "CE04";

    /**
     * APエラー(削除対象データが既に削除済みエラー) です。
     */
    public static final String ERROR_DELETE_AGAIN = "CE05";

    /**
     * 機能モードです。
     */
    private int opSbt = NullValueConstants.INT_NULL;

    /**
     * 対応履歴IDです。
     */
    private long taiouRId = NullValueConstants.LONG_NULL;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * ファイル数です。
     */
    private int fileCount = 0;

    /**
     * ファイル一覧です。
     */
    private List relatedFileList;

    // CWK2-0163 SI4 追加開始
    /**
     * 関連ファイルの上限値です。
     */
    private int relatedFileMaxSize;
    // CWK2-0163 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComRelatedFileBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComRelatedFileBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 機能モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能モード
     */
    public int getOpSbt() {
        return opSbt;
    }

    /**
     * <p>[概 要] 機能モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpSbt 機能モード
     */
    public void setOpSbt(int newOpSbt) {
        opSbt = newOpSbt;
    }

    /**
     * <p>[概 要] 対応履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public long getTaiouRId() {
        return taiouRId;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRId 対応履歴ID
     */
    public void setTaiouRId(long newTaiouRId) {
        taiouRId = newTaiouRId;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信履歴ＩＤ
     */
    public long getRenHaisnSId() {
        return renHaisnSId;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenHaisnSId 連絡・情報配信履歴ＩＤ
     */
    public void setRenHaisnSId(long newRenHaisnSId) {
        renHaisnSId = newRenHaisnSId;
    }

    /**
     * <p>[概 要] 登録済み関連ファイル数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録済み関連ファイル数
     */
    public int getFileCount() {
        return fileCount;
    }

    /**
     * <p>[概 要] 登録済み関連ファイル数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileCount 登録済み関連ファイル数
     */
    public void setFileCount(int newFileCount) {
        fileCount = newFileCount;
    }

    /**
     * <p>[概 要] 関連ファイル登録・削除・ダウンロード情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル登録・削除・ダウンロード情報
     */
    public List getRelatedFileList() {
        return relatedFileList;
    }

    /**
     * <p>[概 要] 関連ファイル登録・削除・ダウンロード情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelatedFileList 関連ファイル登録・削除・ダウンロード情報
     */
    public void setRelatedFileList(List newRelatedFileList) {
        relatedFileList = newRelatedFileList;
    }

    /**
     * <p>[概 要] 関連ファイルの上限値を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163 SI4修正により追加。</p>
     * @return 関連ファイルの上限値(KB単位)
     */
    public int getRelatedFileMaxSize() {
        return relatedFileMaxSize;
    }

    /**
     * <p>[概 要] 関連ファイルの上限値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163 SI4修正により追加。</p>
     * @param size 関連ファイルの上限(KB単位)
     */
    public void setRelatedFileMaxSize(int size) {
        relatedFileMaxSize = size;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", opSbt = ");
        sb.append(opSbt);
        sb.append(", taiouRId = ");
        sb.append(taiouRId);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", fileCount = ");
        sb.append(fileCount);
        sb.append(", relatedFileList = ");
        sb.append(relatedFileList);
        // CWK2-0163 SI4 追加開始
        sb.append(", relatedFileMaxSize = ");
        sb.append(relatedFileMaxSize);
        // CWK2-0163 SI4 追加終了

        return sb.toString();

    }

}

/*
 * $Log: SComRelatedFileBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
