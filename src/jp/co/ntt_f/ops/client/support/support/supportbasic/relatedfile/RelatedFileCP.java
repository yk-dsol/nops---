package jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.common.transitioncontrol.ITransitionControlData;
import jp.co.ntt_f.ops.client.common.transitioncontrol.NotSupportedException;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;

/**
 * <p>[概 要] 関連ファイル画面遷移パラメータ情報を表現します。</p>
 * <p>[詳 細] 画面間の遷移パラメータ受け渡しを実装する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/20 CWK2-0089 SI3 リソース改善 対応。
 * <p>        2006/07/07 CWK2-0051PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/20 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/07/07 山口 優 CWK2-0051PT2 対応
 */
// CWK2-0051PT2 修正行
//public class RelatedFileCP {
public class RelatedFileCP implements ITransitionControlData {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedFileCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0089 SI3 リソース改善 追加開始
    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "関連ファイル画面間パラメータ";
    // CWK2-0089 SI3 リソース改善 追加終了

    /**
     * 機能モード（選択）です。
     */
    public static final String FUNCMODE_CHOOSE = "C";

    /**
     * 機能モード（参照）です。
     */
    public static final String FUNCMODE_REFER = "R";

    /**
     * 機能モード（更新）です。
     */
    public static final String FUNCMODE_UPDATE = "U";

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 機能モードです。
     */
    private String funcMode;

    /**
     * 対応番号です。
     */
    private String taiouNo;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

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
     * 追加ファイル（ファイル名）です。
     */
    private String[] tempFileName = null;

    /**
     * 追加ファイルリスト（ファイル名）です。
     */
    private String[] tempFilePath = null;

    /**
     * 添付ファイルリスト（ファイル中身）です。
     */
    private byte[][] tempFileContent = null;

    /**
     * 削除ファイルリスト（ファイル履歴ID）です。
     */
    private String[] delFileRId = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelatedFileCP() {
        super();
    }

    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {
        return gamenId;
    }

    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
    }

    /**
     * <p>[概 要] 機能モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能モード
     */
    public String getFuncMode() {
        return funcMode;
    }

    /**
     * <p>[概 要] 機能モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFuncMode 機能モード
     */
    public void setFuncMode(String newFuncMode) {
        funcMode = newFuncMode;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 対応番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }

    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 対応装置名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotNm 対応装置名称
     */
    public void setTaiouSotNm(String newTaiouSotNm) {
        taiouSotNm = newTaiouSotNm;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {
        sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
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
     * <p>[概 要] ファイル数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル数
     */
    public int getFileCount() {
        return fileCount;
    }

    /**
     * <p>[概 要] ファイル数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFileCount ファイル数
     */
    public void setFileCount(int newFileCount) {
        fileCount = newFileCount;
    }

    /**
     * <p>[概 要] 追加ファイル（ファイル名）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加ファイル（ファイル名）
     */
    public String[] getTempFileName() {
        return tempFileName;
    }

    /**
     * <p>[概 要] 追加ファイル（ファイル名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileName 追加ファイル（ファイル名）
     */
    public void setTempFileName(String[] newTempFileName) {
        tempFileName = newTempFileName;
    }

    /**
     * <p>[概 要] 追加ファイルリスト（ファイル名）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加ファイルリスト（ファイル名）
     */
    public String[] getTempFilePath() {
        return tempFilePath;
    }

    /**
     * <p>[概 要] 追加ファイルリスト（ファイル名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFilePath 追加ファイルリスト（ファイル名）
     */
    public void setTempFilePath(String[] newTempFilePath) {
        tempFilePath = newTempFilePath;
    }

    /**
     * <p>[概 要] 追加ファイルリスト（ファイル中身）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加ファイルリスト（ファイル中身）
     */
    public byte[][] getTempFileContent() {
        return tempFileContent;
    }

    /**
     * <p>[概 要] 追加ファイルリスト（ファイル中身）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileContent 追加ファイルリスト（ファイル中身）
     */
    public void setTempFileContent(byte[][] newTempFileContent) {
        tempFileContent = newTempFileContent;
    }

    /**
     * <p>[概 要] 削除ファイルリスト（ファイル履歴ID）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除ファイルリスト（ファイル履歴ID）
     */
    public String[] getDelFileRId() {
        return delFileRId;
    }

    /**
     * <p>[概 要] 削除ファイルリスト（ファイル履歴ID）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelFileRId 削除ファイルリスト（ファイル履歴ID）
     */
    public void setDelFileRId(String[] newDelFileRId) {
        delFileRId = newDelFileRId;
    }

    /**
     * <p>[概 要] アップロード対象ファイルを読み込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル読み込み結果
     * @throws IOException ファイル読み込みエラー
     */
    public List getRelatedFileListToSend() throws IOException {
        String path = "";
        String fileNm = "";
        List doFileList = null;

        // CWK2-0089 SI3 リソース改善 追加開始
        BufferedInputStream input = null;

        try {

            doFileList = new ArrayList();

            if (delFileRId != null) {
                for (int i = 0; i < delFileRId.length; i++) {
                    SComRelatedFileInfoBO bo = new SComRelatedFileInfoBO();
                    bo.setAddDelFlg(SComRelatedFileInfoBO.DEL_FLG);
                    bo.setTaiouTenpRid(Long.parseLong(delFileRId[i]));
                    doFileList.add(bo);
                }
            }
            if (tempFilePath != null) {
                for (int i = 0; i < tempFilePath.length; i++) {
                    path = tempFilePath[i];
                    fileNm = tempFileName[i];
                    SComRelatedFileInfoBO bo = new SComRelatedFileInfoBO();
                    bo.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
                    bo.setTempFilePath(path);
                    bo.setTempFileNm(fileNm);
//                    int idx = path.lastIndexOf("\\");
//                    if (idx >= 0) {
//                        bo.setTempFileNm(path.substring(idx + 1));
//                    } else {
//                        bo.setTempFileNm(path);
//                    }
                    boolean readFlg = true;

                    if (tempFileContent != null) {
                        if (i < tempFileContent.length) {
                            if (tempFileContent[i] != null) {
                                if (tempFileContent[i].length > 0) {
                                    readFlg = false;
                                }
                            }
                        }
                    }

                    if (readFlg) {
                        File file = new File(path);
                        long len = file.length();
//                        BufferedInputStream input = new BufferedInputStream(new FileInputStream(path));
                        input = new BufferedInputStream(new FileInputStream(path));
                        byte[] data = new byte[(int) len];
                        input.read(data);
                        input.close();

                        bo.setTempFile(data);
                        bo.setTempFileSize(len);
                    } else {
                        bo.setTempFile(tempFileContent[i]);
                        bo.setTempFileSize(tempFileContent[i].length);
                    }

                    doFileList.add(bo);
                }
            }

        } catch (IOException e) {
            new IOException(path);
        } finally {

            // 出力ストリームがある場合
            if (input != null) {

                try {

                    // 出力ストリームを閉じる
                    input.close();
                } catch (IOException e) {

                    // 警告ログを出力
                    WarningLogHelper warningLogHelper = new WarningLogHelper();
                    warningLogHelper.setExecutorName(FUNCTION_NAME);
                    warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    warningLogHelper.setMessageId("LZ00110");
                    warningLogHelper.setException(e);
                    warningLogHelper.writeLog();
                }
            }
        }
        // CWK2-0089 SI3 リソース改善 追加終了
        return doFileList;
    }

    /**
     * <p>[概 要] 2重生成判定で使用する対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051PT2対応により追加。</p>
     * @return 対応基本ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getSupportBasicId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051PT2対応により追加。</p>
     * @return 警報ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getAlarmId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用するビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051PT2対応により追加。</p>
     * @return ビルID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public String getBilId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する明細IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0051PT2対応により追加。</p>
     * @return 明細ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getRowId() throws NotSupportedException {
        throw new NotSupportedException();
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
        sb.append(", gamenId = ");
        sb.append(gamenId);
        // CWK2-0051PT2 追加開始
        sb.append(", supportBasicId = NotSupported");
        sb.append(", alarmId = NotSupported");
        sb.append(", bilId = NotSupported");
        sb.append(", rowId = NotSupported");
        // CWK2-0051PT2 追加終了

        return sb.toString();

    }
}

/*
 * $Log: RelatedFileCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
